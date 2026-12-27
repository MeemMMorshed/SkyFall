package org.o7planning.bombs;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import java.util.ArrayList;
import java.util.Random;

/* JADX INFO: loaded from: base/dex/classes.dex */
public class GameView extends View {
    static int dHeight;
    static int dWidth;
    float TEXT_SIZE;
    final long UPDATE_MILLIS;
    Bitmap background;
    ArrayList<bomb> bombs;
    Context context;
    Bitmap ground;
    Handler handler;
    Paint healthPaint;
    int life;
    float oldX;
    float oldplayerX;
    Bitmap player;
    float playerX;
    float playerY;
    int points;
    Random random;
    Rect rectBackground;
    Rect rectGround;
    Runnable runnable;
    Paint textPaint;

    public GameView(Context context) {
        super(context);
        this.UPDATE_MILLIS = 30L;
        this.textPaint = new Paint();
        this.healthPaint = new Paint();
        this.TEXT_SIZE = 120.0f;
        this.points = 0;
        this.life = 3;
        this.context = context;
        this.ground = BitmapFactory.decodeResource(getResources(), R.drawable.grass_cropped_cropped);
        this.player = BitmapFactory.decodeResource(getResources(), R.drawable.henry);
        this.background = BitmapFactory.decodeResource(getResources(), R.drawable.background);
        Display defaultDisplay = ((Activity) getContext()).getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        dWidth = point.x;
        dHeight = point.y;
        this.rectBackground = new Rect(0, 0, dWidth, dHeight);
        this.rectGround = new Rect(0, dHeight - this.ground.getHeight(), dWidth, dHeight);
        this.handler = new Handler();
        this.runnable = new Runnable() { // from class: org.o7planning.bombs.GameView.1
            @Override // java.lang.Runnable
            public void run() {
                GameView.this.invalidate();
            }
        };
        this.textPaint.setColor(Color.rgb(255, 165, 0));
        this.textPaint.setTextSize(this.TEXT_SIZE);
        this.textPaint.setTextAlign(Paint.Align.LEFT);
        this.healthPaint.setColor(-16711936);
        this.random = new Random();
        this.playerX = (dWidth / 2) - (this.player.getWidth() / 2);
        this.playerY = (dHeight - this.ground.getHeight()) - this.player.getHeight();
        this.bombs = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            this.bombs.add(new bomb(context));
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.background, (Rect) null, this.rectBackground, (Paint) null);
        canvas.drawBitmap(this.ground, (Rect) null, this.rectGround, (Paint) null);
        canvas.drawBitmap(this.player, this.playerX, this.playerY, (Paint) null);
        for (int i = 0; i < this.bombs.size(); i++) {
            canvas.drawBitmap(this.bombs.get(i).getbomb(this.bombs.get(i).bombFrame), this.bombs.get(i).bombX, this.bombs.get(i).bombY, (Paint) null);
            this.bombs.get(i).bombFrame++;
            if (this.bombs.get(i).bombFrame > 2) {
                this.bombs.get(i).bombFrame = 0;
            }
            this.bombs.get(i).bombY += this.bombs.get(i).bombVelocity;
            if (this.bombs.get(i).bombY + this.bombs.get(i).getbombHeight() >= dHeight - this.ground.getHeight()) {
                this.points += 10;
                this.bombs.get(i).resetPosition();
            }
        }
        for (int i2 = 0; i2 < this.bombs.size(); i2++) {
            if (this.bombs.get(i2).bombX + this.bombs.get(i2).getbombWidth() >= this.playerX && this.bombs.get(i2).bombX <= this.playerX + this.player.getWidth() && this.bombs.get(i2).bombY + this.bombs.get(i2).getbombWidth() >= this.playerY && this.bombs.get(i2).bombY + this.bombs.get(i2).getbombWidth() <= this.playerY + this.player.getHeight()) {
                this.life--;
                this.bombs.get(i2).resetPosition();
                if (this.life == 0) {
                    Intent intent = new Intent(this.context, (Class<?>) GameOver.class);
                    intent.putExtra("points", this.points);
                    this.context.startActivity(intent);
                    ((Activity) this.context).finish();
                }
            }
        }
        for (int i3 = 0; i3 < 3; i3++) {
        }
        int i4 = this.life;
        if (i4 == 2) {
            this.healthPaint.setColor(InputDeviceCompat.SOURCE_ANY);
        } else if (i4 == 1) {
            this.healthPaint.setColor(SupportMenu.CATEGORY_MASK);
        }
        int i5 = dWidth;
        canvas.drawRect(i5 - 200, 30.0f, (i5 - 200) + (this.life * 60), 80.0f, this.healthPaint);
        canvas.drawText(BuildConfig.FLAVOR + this.points, 20.0f, this.TEXT_SIZE, this.textPaint);
        this.handler.postDelayed(this.runnable, 30L);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        if (motionEvent.getY() < this.playerY) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.oldX = motionEvent.getX();
            this.oldplayerX = this.playerX;
        }
        if (action != 2) {
            return true;
        }
        float f = this.oldplayerX - (this.oldX - x);
        if (f <= 0.0f) {
            this.playerX = 0.0f;
            return true;
        }
        if (f >= dWidth - this.player.getWidth()) {
            this.playerX = dWidth - this.player.getWidth();
            return true;
        }
        this.playerX = f;
        return true;
    }
}
