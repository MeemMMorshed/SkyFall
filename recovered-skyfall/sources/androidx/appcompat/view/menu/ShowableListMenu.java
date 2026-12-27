package androidx.appcompat.view.menu;

import android.widget.ListView;

/* JADX INFO: loaded from: base/dex/classes.dex */
public interface ShowableListMenu {
    void dismiss();

    ListView getListView();

    boolean isShowing();

    void show();
}
