package z0;

import android.view.inputmethod.EditorInfo;
import androidx.core.app.NotificationCompat;
import j3.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.ImeOptions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a=\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/view/inputmethod/EditorInfo;", "", "text", "Lj3/e3;", "selection", "Lo3/u;", "imeOptions", "", "", "contentMimeTypes", "", "b", "(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLo3/u;[Ljava/lang/String;)V", "", "bits", "flag", "", "a", "(II)Z", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditorInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorInfo.android.kt\nandroidx/compose/foundation/text/input/internal/EditorInfo_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class h0 {
    private static final boolean a(int i6, int i7) {
        return (i6 & i7) == i7;
    }

    public static final void b(@NotNull EditorInfo editorInfo, @NotNull CharSequence charSequence, long j6, @NotNull ImeOptions imeOptions, @Nullable String[] strArr) {
        int imeAction = imeOptions.getImeAction();
        o3.t.Companion companion = o3.t.INSTANCE;
        int i6 = 3;
        int i7 = 6;
        if (o3.t.m(imeAction, companion.a())) {
            if (!imeOptions.getSingleLine()) {
                i7 = 0;
            }
        } else if (o3.t.m(imeAction, companion.e())) {
            i7 = 1;
        } else if (o3.t.m(imeAction, companion.c())) {
            i7 = 2;
        } else if (o3.t.m(imeAction, companion.d())) {
            i7 = 5;
        } else if (o3.t.m(imeAction, companion.f())) {
            i7 = 7;
        } else if (o3.t.m(imeAction, companion.g())) {
            i7 = 3;
        } else if (o3.t.m(imeAction, companion.h())) {
            i7 = 4;
        } else if (!o3.t.m(imeAction, companion.b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i7;
        imeOptions.i();
        n1.f23181a.a(editorInfo, imeOptions.getHintLocales());
        int keyboardType = imeOptions.getKeyboardType();
        o3.a0.Companion companion2 = o3.a0.INSTANCE;
        if (o3.a0.n(keyboardType, companion2.h())) {
            i6 = 1;
        } else if (o3.a0.n(keyboardType, companion2.a())) {
            editorInfo.imeOptions |= androidx.customview.widget.a.INVALID_ID;
            i6 = 1;
        } else if (o3.a0.n(keyboardType, companion2.d())) {
            i6 = 2;
        } else if (!o3.a0.n(keyboardType, companion2.g())) {
            if (o3.a0.n(keyboardType, companion2.j())) {
                i6 = 17;
            } else if (o3.a0.n(keyboardType, companion2.c())) {
                i6 = 33;
            } else if (o3.a0.n(keyboardType, companion2.f())) {
                i6 = 129;
            } else if (o3.a0.n(keyboardType, companion2.e())) {
                i6 = 18;
            } else {
                if (!o3.a0.n(keyboardType, companion2.b())) {
                    throw new IllegalStateException("Invalid Keyboard Type");
                }
                i6 = 8194;
            }
        }
        editorInfo.inputType = i6;
        if (!imeOptions.getSingleLine() && a(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (o3.t.m(imeOptions.getImeAction(), companion.a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (a(editorInfo.inputType, 1)) {
            int capitalization = imeOptions.getCapitalization();
            o3.z.Companion companion3 = o3.z.INSTANCE;
            if (o3.z.i(capitalization, companion3.a())) {
                editorInfo.inputType |= NotificationCompat.FLAG_BUBBLE;
            } else if (o3.z.i(capitalization, companion3.e())) {
                editorInfo.inputType |= 8192;
            } else if (o3.z.i(capitalization, companion3.c())) {
                editorInfo.inputType |= 16384;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = e3.n(j6);
        editorInfo.initialSelEnd = e3.i(j6);
        a5.a.e(editorInfo, charSequence);
        if (strArr != null) {
            a5.a.c(editorInfo, strArr);
        }
        editorInfo.imeOptions |= 33554432;
        if (!x0.b.a() || o3.a0.n(imeOptions.getKeyboardType(), companion2.f()) || o3.a0.n(imeOptions.getKeyboardType(), companion2.e())) {
            a5.a.f(editorInfo, false);
        } else {
            a5.a.f(editorInfo, true);
            g0.f23138a.a(editorInfo);
        }
    }

    public static /* synthetic */ void c(EditorInfo editorInfo, CharSequence charSequence, long j6, ImeOptions imeOptions, String[] strArr, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            strArr = null;
        }
        b(editorInfo, charSequence, j6, imeOptions, strArr);
    }
}
