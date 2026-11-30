package com.disney.hkdlcore.views.components;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.databinding.HyperionTextFieldBinding;
import com.disney.hkdlcore.extensions.ViewKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010&\u001a\u00020\u001dH\u0002J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u000bH\u0002J\u0006\u0010)\u001a\u00020\u001dR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\u00020!X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/disney/hkdlcore/views/components/HyperionTextField;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", C4Constants.LogDomain.DEFAULT, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isShowPassword", C4Constants.LogDomain.DEFAULT, "()Z", "setShowPassword", "(Z)V", "value", C4Constants.LogDomain.DEFAULT, "hints", "getHints", "()Ljava/lang/String;", "setHints", "(Ljava/lang/String;)V", "layoutType", "Lcom/disney/hkdlcore/views/components/HyperionTextField$LayoutType;", "getLayoutType", "()Lcom/disney/hkdlcore/views/components/HyperionTextField$LayoutType;", "setLayoutType", "(Lcom/disney/hkdlcore/views/components/HyperionTextField$LayoutType;)V", "setOnEditorActionListener", C4Constants.LogDomain.DEFAULT, "l", "Landroid/widget/TextView$OnEditorActionListener;", "binding", "Lcom/disney/hkdlcore/databinding/HyperionTextFieldBinding;", "getBinding", "()Lcom/disney/hkdlcore/databinding/HyperionTextFieldBinding;", "setBinding", "(Lcom/disney/hkdlcore/databinding/HyperionTextFieldBinding;)V", "renderLayout", "setShowHidePassword", "isShow", "clearUserInput", "LayoutType", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HyperionTextField extends LinearLayout {
    public static final int $stable = 8;
    public HyperionTextFieldBinding binding;
    private String hints;
    private boolean isShowPassword;
    private LayoutType layoutType;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/hkdlcore/views/components/HyperionTextField$LayoutType;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "NORMAL", "PASSWORD", "DROPDOWN", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum LayoutType {
        NORMAL(0),
        PASSWORD(1),
        DROPDOWN(2);

        private final int id;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/hkdlcore/views/components/HyperionTextField$LayoutType$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "fromInt", "Lcom/disney/hkdlcore/views/components/HyperionTextField$LayoutType;", "value", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nHyperionTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionTextField.kt\ncom/disney/hkdlcore/views/components/HyperionTextField$LayoutType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,139:1\n1400#2,2:140\n*S KotlinDebug\n*F\n+ 1 HyperionTextField.kt\ncom/disney/hkdlcore/views/components/HyperionTextField$LayoutType$Companion\n*L\n33#1:140,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0017  */
            /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
            public final LayoutType fromInt(int value) {
                for (LayoutType layoutType : LayoutType.values()) {
                    if (layoutType.getId() == value) {
                        if (layoutType == null) {
                            return LayoutType.NORMAL;
                        }
                        return layoutType;
                    }
                }
                layoutType = null;
                if (layoutType == null) {
                    return LayoutType.NORMAL;
                }
                return layoutType;
            }

            private Companion() {
            }
        }

        LayoutType(int i) {
            this.id = i;
        }

        public static EnumEntries<LayoutType> getEntries() {
            return $ENTRIES;
        }

        public final int getId() {
            return this.id;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutType.values().length];
            try {
                iArr[LayoutType.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutType.PASSWORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutType.DROPDOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HyperionTextField(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void renderLayout() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.layoutType.ordinal()];
        if (i == 1) {
            getBinding().tvHideShow.setVisibility(8);
            getBinding().etContent.setInputType(16385);
        } else if (i == 2) {
            getBinding().tvHideShow.setVisibility(0);
            setShowHidePassword(this.isShowPassword);
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        HyperionTextFieldBinding binding = getBinding();
        binding.textInputLayoutContent.setHint(this.hints);
        binding.textInputLayoutContent.setDefaultHintTextColor(ColorStateList.valueOf(androidx.core.content.a.getColor(getContext(), R.color.hyperion_cool_gray_700)));
        TextView textView = binding.tvHideShow;
        Intrinsics.checkNotNullExpressionValue(textView, "tvHideShow");
        ViewKt.setAutoBold(textView);
        binding.tvHideShow.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.components.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HyperionTextField.renderLayout$lambda$0$0(this.a, view);
            }
        });
        binding.etContent.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.hkdlcore.views.components.q
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                HyperionTextField.renderLayout$lambda$0$1(this.a, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderLayout$lambda$0$0(HyperionTextField hyperionTextField, View view) {
        boolean z = !hyperionTextField.isShowPassword;
        hyperionTextField.isShowPassword = z;
        hyperionTextField.setShowHidePassword(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderLayout$lambda$0$1(HyperionTextField hyperionTextField, View view, boolean z) {
        hyperionTextField.getBinding().stateIndicator.setVisibility(z ? 0 : 8);
    }

    private final void setShowHidePassword(boolean isShow) {
        if (isShow) {
            TextView textView = getBinding().tvHideShow;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(ViewKt.localize(context, "login_form.password.hide"));
            getBinding().etContent.setInputType(1);
            return;
        }
        TextView textView2 = getBinding().tvHideShow;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setText(ViewKt.localize(context2, "login_form.password.show"));
        getBinding().etContent.setInputType(129);
    }

    public final void clearUserInput() {
        Editable text = getBinding().etContent.getText();
        if (text != null) {
            text.clear();
        }
    }

    public final HyperionTextFieldBinding getBinding() {
        HyperionTextFieldBinding hyperionTextFieldBinding = this.binding;
        if (hyperionTextFieldBinding != null) {
            return hyperionTextFieldBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final String getHints() {
        return this.hints;
    }

    public final LayoutType getLayoutType() {
        return this.layoutType;
    }

    /* JADX INFO: renamed from: isShowPassword, reason: from getter */
    public final boolean getIsShowPassword() {
        return this.isShowPassword;
    }

    public final void setBinding(HyperionTextFieldBinding hyperionTextFieldBinding) {
        Intrinsics.checkNotNullParameter(hyperionTextFieldBinding, "<set-?>");
        this.binding = hyperionTextFieldBinding;
    }

    public final void setHints(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.hints = str;
        getBinding().textInputLayoutContent.setHint(this.hints);
    }

    public final void setLayoutType(LayoutType layoutType) {
        Intrinsics.checkNotNullParameter(layoutType, "<set-?>");
        this.layoutType = layoutType;
    }

    public final void setOnEditorActionListener(TextView.OnEditorActionListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        getBinding().etContent.setOnEditorActionListener(l);
    }

    public final void setShowPassword(boolean z) {
        this.isShowPassword = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HyperionTextField(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HyperionTextField(Context context, AttributeSet attributeSet, int i) throws NoWhenBranchMatchedException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String str = C4Constants.LogDomain.DEFAULT;
        this.hints = C4Constants.LogDomain.DEFAULT;
        this.layoutType = LayoutType.NORMAL;
        if (isInEditMode()) {
            View.inflate(context, R.layout.hyperion_text_field, this);
            return;
        }
        HyperionTextFieldBinding hyperionTextFieldBindingInflate = HyperionTextFieldBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(hyperionTextFieldBindingInflate, "inflate(...)");
        setBinding(hyperionTextFieldBindingInflate);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.HyperionTextField, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.HyperionTextField_hints);
            if (string != null) {
                str = string;
            }
            setHints(str);
            this.layoutType = LayoutType.INSTANCE.fromInt(typedArrayObtainStyledAttributes.getInteger(R.styleable.HyperionTextField_layoutType, 0));
            getBinding().etContent.setImeOptions(typedArrayObtainStyledAttributes.getInt(R.styleable.HyperionTextField_android_imeOptions, 0));
            getBinding().etContent.setFilters(new InputFilter[]{new InputFilter.LengthFilter(typedArrayObtainStyledAttributes.getInt(R.styleable.HyperionTextField_android_maxLength, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS))});
            typedArrayObtainStyledAttributes.recycle();
            renderLayout();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ HyperionTextField(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
