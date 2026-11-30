package com.disney.wdpro.support.views;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010%R\"\u0010)\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010'\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/support/views/GlueTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "h", "()V", "c", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "text", "f", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "g", "(Landroid/util/AttributeSet;)V", "Landroid/widget/TextView$BufferType;", com.disney.wdpro.support.dialog.p.TYPE, "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "", "ready", "Z", "", "cachedKey", "Ljava/lang/String;", "cachedDocType", "I", "cachedTranslation", "docType", "getDocType", "()I", "setDocType", "(I)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGlueTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlueTextView.kt\ncom/disney/wdpro/support/views/GlueTextView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GlueTextView.kt\ncom/disney/wdpro/support/views/GlueTextViewKt\n*L\n1#1,147:1\n1#2:148\n141#3,5:149\n*S KotlinDebug\n*F\n+ 1 GlueTextView.kt\ncom/disney/wdpro/support/views/GlueTextView\n*L\n81#1:149,5\n*E\n"})
public final class GlueTextView extends AppCompatTextView {
    public static final int $stable = 8;
    private int cachedDocType;

    @Nullable
    private String cachedKey;

    @Nullable
    private String cachedTranslation;
    private int docType;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private boolean ready;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GlueTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, new int[]{R.attr.text});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            CharSequence text = typedArrayObtainStyledAttributes.getText(0);
            if (text != null) {
                setText(text);
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final CharSequence f(CharSequence text) {
        if (this.glueTextUtil == null) {
            return text;
        }
        String string = text.toString();
        String strB = com.disney.wdpro.facility.flex.m.b(getGlueTextUtil(), string, this.docType);
        return !Intrinsics.areEqual(strB, string) ? strB : text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void h() {
        try {
            Object applicationContext = getContext().getApplicationContext();
            if (!(applicationContext instanceof h80.p)) {
                throw new IllegalStateException("Application must implement SupportComponentProvider");
            }
            ((h80.p) applicationContext).w().h(this);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(@Nullable AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, h80.n.GlueTextView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.docType = typedArrayObtainStyledAttributes.getInt(h80.n.GlueTextView_gluetextdoc, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int getDocType() {
        return this.docType;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final void setDocType(int i) {
        this.docType = i;
    }

    public final void setGlueTextUtil(@NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.glueTextUtil = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(@Nullable CharSequence text, @Nullable TextView.BufferType type) {
        String str;
        if (text == null || text.length() == 0 || !this.ready) {
            super/*android.widget.TextView*/.setText(text, type);
            return;
        }
        String string = text.toString();
        if (Intrinsics.areEqual(string, this.cachedKey) && this.docType == this.cachedDocType && (str = this.cachedTranslation) != null) {
            super/*android.widget.TextView*/.setText(str, type);
            return;
        }
        if (Intrinsics.areEqual(string, this.cachedTranslation) && this.docType == this.cachedDocType) {
            super/*android.widget.TextView*/.setText(text, type);
            return;
        }
        CharSequence charSequenceF = f(text);
        String string2 = charSequenceF.toString();
        if (Intrinsics.areEqual(string2, string)) {
            this.cachedKey = null;
            this.cachedDocType = -1;
            this.cachedTranslation = null;
        } else {
            this.cachedKey = string;
            this.cachedDocType = this.docType;
            this.cachedTranslation = string2;
        }
        super/*android.widget.TextView*/.setText(charSequenceF, type);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GlueTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cachedDocType = -1;
        h();
        g(attributeSet);
        this.ready = true;
        if (attributeSet != null) {
            c(context, attributeSet);
        }
    }

    public /* synthetic */ GlueTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
