package im;

import com.disney.wdpro.aligator.NavigationEntry;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface b {
    default void navigate(String str) {
    }

    void navigate(String str, NavigationEntry<?> navigationEntry);
}
