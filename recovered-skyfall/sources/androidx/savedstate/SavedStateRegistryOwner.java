package androidx.savedstate;

import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: base/dex/classes.dex */
public interface SavedStateRegistryOwner extends LifecycleOwner {
    SavedStateRegistry getSavedStateRegistry();
}
