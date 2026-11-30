package com.disney.wdpro.photopasslib.ui.linker.manual;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.widget.EditText;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016J(\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdInputTextWatcher;", "Landroid/text/TextWatcher;", "editText", "Landroid/widget/EditText;", "photoPassIdFormatter", "Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdFormatter;", "textValidator", "Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassCodeFormatValidator;", "photoPassIDTextInputListener", "Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdInputTextWatcher$PhotoPassIDTextInputListener;", "<init>", "(Landroid/widget/EditText;Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdFormatter;Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassCodeFormatValidator;Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdInputTextWatcher$PhotoPassIDTextInputListener;)V", "isFormatting", "Ljava/util/concurrent/atomic/AtomicBoolean;", "beforeTextChanged", "", "charSequence", "", "i", "", "i2", "i3", "onTextChanged", "afterTextChanged", "editable", "Landroid/text/Editable;", "PhotoPassIDTextInputListener", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassIdInputTextWatcher implements TextWatcher {
    public static final int $stable = 8;

    @NotNull
    private final EditText editText;

    @NotNull
    private final AtomicBoolean isFormatting;

    @Nullable
    private final PhotoPassIDTextInputListener photoPassIDTextInputListener;

    @NotNull
    private final PhotoPassIdFormatter photoPassIdFormatter;

    @NotNull
    private final PhotoPassCodeFormatValidator textValidator;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdInputTextWatcher$PhotoPassIDTextInputListener;", "", "onCodeChange", "", "isValid", "", "passCode", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PhotoPassIDTextInputListener {
        void onCodeChange(boolean isValid, @Nullable String passCode);
    }

    public PhotoPassIdInputTextWatcher(@NotNull EditText editText, @NotNull PhotoPassIdFormatter photoPassIdFormatter, @NotNull PhotoPassCodeFormatValidator photoPassCodeFormatValidator, @Nullable PhotoPassIDTextInputListener photoPassIDTextInputListener) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(photoPassIdFormatter, "photoPassIdFormatter");
        Intrinsics.checkNotNullParameter(photoPassCodeFormatValidator, "textValidator");
        this.editText = editText;
        this.photoPassIdFormatter = photoPassIdFormatter;
        this.textValidator = photoPassCodeFormatValidator;
        this.photoPassIDTextInputListener = photoPassIDTextInputListener;
        this.isFormatting = new AtomicBoolean(false);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(@NotNull Editable editable) {
        Intrinsics.checkNotNullParameter(editable, "editable");
        if (this.isFormatting.get()) {
            return;
        }
        this.isFormatting.set(true);
        String str = this.photoPassIdFormatter.format(editable);
        if (!Intrinsics.areEqual(editable.toString(), str)) {
            editable.replace(0, editable.length(), str, 0, str.length());
            int selectionEnd = Selection.getSelectionEnd(editable);
            boolean z = selectionEnd == editable.length();
            int length = this.editText.getText().length();
            EditText editText = this.editText;
            if (z) {
                selectionEnd = length;
            }
            editText.setSelection(selectionEnd);
        }
        this.isFormatting.set(false);
        if (this.photoPassIDTextInputListener != null) {
            this.photoPassIDTextInputListener.onCodeChange(str.length() > 0 && this.textValidator.isDisplayingValidCode(), str);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
    }
}
