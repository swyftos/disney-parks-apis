package androidx.test.espresso;

import android.view.View;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface FailureHandler {
    void handle(Throwable th, Matcher<View> matcher);
}
