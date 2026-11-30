package o3;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.core.app.NotificationCompat;
import j3.e3;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroid/view/inputmethod/EditorInfo;", "", "i", "(Landroid/view/inputmethod/EditorInfo;)V", "Lo3/u;", "imeOptions", "Lo3/t0;", "textFieldValue", "h", "(Landroid/view/inputmethod/EditorInfo;Lo3/u;Lo3/t0;)V", "Landroid/view/Choreographer;", "Ljava/util/concurrent/Executor;", "d", "(Landroid/view/Choreographer;)Ljava/util/concurrent/Executor;", "", "bits", "flag", "", "g", "(II)Z", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextInputServiceAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,582:1\n1#2:583\n*E\n"})
public final class a1 {
    @NotNull
    public static final Executor d(@NotNull final Choreographer choreographer) {
        return new Executor() { // from class: o3.y0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                a1.e(choreographer, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Choreographer choreographer, final Runnable runnable) {
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: o3.z0
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j6) {
                a1.f(runnable, j6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Runnable runnable, long j6) {
        runnable.run();
    }

    private static final boolean g(int i6, int i7) {
        return (i6 & i7) == i7;
    }

    public static final void h(@NotNull EditorInfo editorInfo, @NotNull ImeOptions imeOptions, @NotNull TextFieldValue textFieldValue) {
        int imeAction = imeOptions.getImeAction();
        t.Companion companion = t.INSTANCE;
        int i6 = 6;
        if (t.m(imeAction, companion.a())) {
            if (!imeOptions.getSingleLine()) {
                i6 = 0;
            }
        } else if (t.m(imeAction, companion.e())) {
            i6 = 1;
        } else if (t.m(imeAction, companion.c())) {
            i6 = 2;
        } else if (t.m(imeAction, companion.d())) {
            i6 = 5;
        } else if (t.m(imeAction, companion.f())) {
            i6 = 7;
        } else if (t.m(imeAction, companion.g())) {
            i6 = 3;
        } else if (t.m(imeAction, companion.h())) {
            i6 = 4;
        } else if (!t.m(imeAction, companion.b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i6;
        imeOptions.i();
        int keyboardType = imeOptions.getKeyboardType();
        a0.Companion companion2 = a0.INSTANCE;
        if (a0.n(keyboardType, companion2.h())) {
            editorInfo.inputType = 1;
        } else if (a0.n(keyboardType, companion2.a())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= androidx.customview.widget.a.INVALID_ID;
        } else if (a0.n(keyboardType, companion2.d())) {
            editorInfo.inputType = 2;
        } else if (a0.n(keyboardType, companion2.g())) {
            editorInfo.inputType = 3;
        } else if (a0.n(keyboardType, companion2.j())) {
            editorInfo.inputType = 17;
        } else if (a0.n(keyboardType, companion2.c())) {
            editorInfo.inputType = 33;
        } else if (a0.n(keyboardType, companion2.f())) {
            editorInfo.inputType = 129;
        } else if (a0.n(keyboardType, companion2.e())) {
            editorInfo.inputType = 18;
        } else {
            if (!a0.n(keyboardType, companion2.b())) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!imeOptions.getSingleLine() && g(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (t.m(imeOptions.getImeAction(), companion.a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (g(editorInfo.inputType, 1)) {
            int capitalization = imeOptions.getCapitalization();
            z.Companion companion3 = z.INSTANCE;
            if (z.i(capitalization, companion3.a())) {
                editorInfo.inputType |= NotificationCompat.FLAG_BUBBLE;
            } else if (z.i(capitalization, companion3.e())) {
                editorInfo.inputType |= 8192;
            } else if (z.i(capitalization, companion3.c())) {
                editorInfo.inputType |= 16384;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = e3.n(textFieldValue.getSelection());
        editorInfo.initialSelEnd = e3.i(textFieldValue.getSelection());
        a5.a.e(editorInfo, textFieldValue.m());
        editorInfo.imeOptions |= 33554432;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(EditorInfo editorInfo) {
        if (androidx.emoji2.text.e.k()) {
            androidx.emoji2.text.e.c().x(editorInfo);
        }
    }
}
