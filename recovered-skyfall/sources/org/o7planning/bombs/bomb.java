package org.o7planning.bombs;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.Random;

/* JADX INFO: loaded from: base/dex/classes.dex */
public class bomb {
    Bitmap[] bomb;
    int bombFrame = 0;
    int bombVelocity;
    int bombX;
    int bombY;
    Random random;

    public bomb(Context context) {
        Bitmap[] bitmapArr = new Bitmap[4];
        this.bomb = bitmapArr;
        bitmapArr[0] = BitmapFactory.decodeResource(context.getResources(), R.drawable.bomb1);
        this.bomb[1] = BitmapFactory.decodeResource(context.getResources(), R.drawable.bomb2);
        this.bomb[2] = BitmapFactory.decodeResource(context.getResources(), R.drawable.bomb3);
        this.bomb[3] = BitmapFactory.decodeResource(context.getResources(), R.drawable.bomb4);
        this.random = new Random();
        resetPosition();
    }

    public Bitmap getbomb(int i) {
        return this.bomb[i];
    }

    public int getbombWidth() {
        return this.bomb[0].getWidth();
    }

    public int getbombHeight() {
        return this.bomb[0].getHeight();
    }

    public void resetPosition() {
        this.bombX = this.random.nextInt(GameView.dWidth - getbombWidth());
        this.bombY = (this.random.nextInt(600) * (-1)) - 200;
        this.bombVelocity = this.random.nextInt(16) + 35;
    }
}
