package j5;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class c extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f18713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f18714b;

    public static class a {
        public boolean a(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z6) {
            return androidx.emoji2.text.e.h(inputConnection, editable, i6, i7, z6);
        }

        public void b(EditorInfo editorInfo) {
            if (androidx.emoji2.text.e.k()) {
                androidx.emoji2.text.e.c().x(editorInfo);
            }
        }
    }

    c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }

    private Editable b() {
        return this.f18713a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i6, int i7) {
        return this.f18714b.a(this, b(), i6, i7, false) || super.deleteSurroundingText(i6, i7);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i6, int i7) {
        return this.f18714b.a(this, b(), i6, i7, true) || super.deleteSurroundingTextInCodePoints(i6, i7);
    }

    c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, a aVar) {
        super(inputConnection, false);
        this.f18713a = textView;
        this.f18714b = aVar;
        aVar.b(editorInfo);
    }
}
