package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PeptasiaTextView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/widget/PeptasiaTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "drawBitmap", "Landroid/graphics/Bitmap;", "text", "", "paint", "Landroid/text/TextPaint;", "getPixels", "", "bitmap", "isCharacterDefined", "", "peptasiaCharacter", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PeptasiaTextView extends AppCompatTextView {
    private static final int TEST_BITMAP_SIZE = 20;
    private static final byte ZERO_BYTE = 0;
    public Map<Integer, View> _$_findViewCache;
    private static final Set<String> validIconsCache = new LinkedHashSet();
    private static final Set<String> invalidIconsCache = new LinkedHashSet();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PeptasiaTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PeptasiaTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeptasiaTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PeptasiaTextView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…extView, defStyleAttr, 0)");
        final String string = typedArrayObtainStyledAttributes.getString(R.styleable.PeptasiaTextView_default_icon);
        string = string == null ? context.getString(R.string.icon_guest_services) : string;
        Intrinsics.checkNotNullExpressionValue(string, "attributes.getString(R.s…ring.icon_guest_services)");
        typedArrayObtainStyledAttributes.recycle();
        addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.support.widget.PeptasiaTextView.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (s == null) {
                    return;
                }
                String string2 = s.toString();
                String str = string;
                PeptasiaTextView peptasiaTextView = this;
                if (Intrinsics.areEqual(string2, str) || PeptasiaTextView.validIconsCache.contains(string2)) {
                    return;
                }
                if (!PeptasiaTextView.invalidIconsCache.contains(string2)) {
                    TextPaint paint = peptasiaTextView.getPaint();
                    Intrinsics.checkNotNullExpressionValue(paint, "paint");
                    if (peptasiaTextView.isCharacterDefined(string2, paint)) {
                        PeptasiaTextView.validIconsCache.add(string2);
                        return;
                    }
                }
                PeptasiaTextView.invalidIconsCache.add(string2);
                peptasiaTextView.setText(str);
                DLog.w("Peptasia character " + string2 + " is not valid, using default instead.", new Object[0]);
            }
        });
    }

    public /* synthetic */ PeptasiaTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCharacterDefined(String peptasiaCharacter, TextPaint paint) {
        for (byte b : getPixels(drawBitmap(peptasiaCharacter, paint))) {
            if (b != 0) {
                return true;
            }
        }
        return false;
    }

    private final byte[] getPixels(Bitmap bitmap) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "buffer.array()");
        return bArrArray;
    }

    private final Bitmap drawBitmap(String text, TextPaint paint) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(20, 20, Bitmap.Config.ALPHA_8);
        new Canvas(bitmapCreateBitmap).drawText(text, 0.0f, 10.0f, paint);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "bitmap");
        return bitmapCreateBitmap;
    }
}
