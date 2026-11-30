package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import java.nio.ByteBuffer;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/widget/PeptasiaTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "peptasiaCharacter", "Landroid/text/TextPaint;", "paint", "", "j", "(Ljava/lang/String;Landroid/text/TextPaint;)Z", "Landroid/graphics/Bitmap;", "bitmap", "", "i", "(Landroid/graphics/Bitmap;)[B", "text", "h", "(Ljava/lang/String;Landroid/text/TextPaint;)Landroid/graphics/Bitmap;", "Companion", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeptasiaTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeptasiaTextView.kt\ncom/disney/wdpro/support/widget/PeptasiaTextView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,88:1\n12980#2,2:89\n*S KotlinDebug\n*F\n+ 1 PeptasiaTextView.kt\ncom/disney/wdpro/support/widget/PeptasiaTextView\n*L\n73#1:89,2\n*E\n"})
public final class PeptasiaTextView extends AppCompatTextView {
    private static final int TEST_BITMAP_SIZE = 20;
    private static final byte ZERO_BYTE = 0;
    public static final int $stable = 8;

    @NotNull
    private static final Set<String> validIconsCache = new LinkedHashSet();

    @NotNull
    private static final Set<String> invalidIconsCache = new LinkedHashSet();

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/disney/wdpro/support/widget/PeptasiaTextView$a", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements TextWatcher {
        final /* synthetic */ String $defaultIcon;
        final /* synthetic */ PeptasiaTextView this$0;

        a(String str, PeptasiaTextView peptasiaTextView) {
            this.$defaultIcon = str;
            this.this$0 = peptasiaTextView;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [android.widget.TextView, com.disney.wdpro.support.widget.PeptasiaTextView] */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (s == null) {
                return;
            }
            String string = s.toString();
            String str = this.$defaultIcon;
            ?? r3 = this.this$0;
            if (Intrinsics.areEqual(string, str) || PeptasiaTextView.validIconsCache.contains(string)) {
                return;
            }
            if (!PeptasiaTextView.invalidIconsCache.contains(string)) {
                TextPaint paint = r3.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                if (r3.j(string, paint)) {
                    PeptasiaTextView.validIconsCache.add(string);
                    return;
                }
            }
            PeptasiaTextView.invalidIconsCache.add(string);
            r3.setText(str);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PeptasiaTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Bitmap h(String text, TextPaint paint) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(20, 20, Bitmap.Config.ALPHA_8);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap).drawText(text, 0.0f, 10.0f, paint);
        return bitmapCreateBitmap;
    }

    private final byte[] i(Bitmap bitmap) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j(String peptasiaCharacter, TextPaint paint) {
        for (byte b : i(h(peptasiaCharacter, paint))) {
            if (b != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PeptasiaTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h70.n.PeptasiaTextView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(h70.n.PeptasiaTextView_default_icon);
        if (string == null) {
            string = context.getString(h70.l.icon_guest_services);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        typedArrayObtainStyledAttributes.recycle();
        addTextChangedListener(new a(string, this));
    }

    public /* synthetic */ PeptasiaTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
