package com.disney.hkdlcore.views.components;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.databinding.HkdlToolbarBinding;
import com.disney.hkdlcore.extensions.ViewKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00110\u0015¢\u0006\u0002\b\u0016H\u0002J\u001f\u0010\u0017\u001a\u00020\u00112\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00110\u0015¢\u0006\u0002\b\u0016J\u001f\u0010\u0018\u001a\u00020\u00112\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00110\u0015¢\u0006\u0002\b\u0016J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u0011H\u0002R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/hkdlcore/views/components/HKDLToolbar;", "Landroidx/appcompat/widget/Toolbar;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", C4Constants.LogDomain.DEFAULT, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdlcore/databinding/HkdlToolbarBinding;", "getBinding", "()Lcom/disney/hkdlcore/databinding/HkdlToolbarBinding;", "setBinding", "(Lcom/disney/hkdlcore/databinding/HkdlToolbarBinding;)V", "setImageButton", C4Constants.LogDomain.DEFAULT, "button", "Landroid/widget/ImageButton;", "builder", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "setLeftImageButton", "setRightImageButton", "setNavbarType", "type", "Lcom/disney/hkdlcore/views/components/NavbarType;", "onBackPressed", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLToolbar extends Toolbar {
    public static final int $stable = 8;
    public HkdlToolbarBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HKDLToolbar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onBackPressed() {
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void setImageButton(ImageButton button, Function1<? super ImageButton, Unit> builder) {
        button.setClickable(true);
        builder.invoke(button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setNavbarType$lambda$1(NavbarType navbarType, HKDLToolbar hKDLToolbar, View view) {
        NavbarType.Back back = (NavbarType.Back) navbarType;
        if (back.getOnClick() == null) {
            hKDLToolbar.onBackPressed();
        } else {
            back.getOnClick().invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setNavbarType$lambda$2(NavbarType navbarType, HKDLToolbar hKDLToolbar, View view) {
        NavbarType.Close close = (NavbarType.Close) navbarType;
        if (close.getOnClick() == null) {
            hKDLToolbar.onBackPressed();
        } else {
            close.getOnClick().invoke();
        }
    }

    public final HkdlToolbarBinding getBinding() {
        HkdlToolbarBinding hkdlToolbarBinding = this.binding;
        if (hkdlToolbarBinding != null) {
            return hkdlToolbarBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(HkdlToolbarBinding hkdlToolbarBinding) {
        Intrinsics.checkNotNullParameter(hkdlToolbarBinding, "<set-?>");
        this.binding = hkdlToolbarBinding;
    }

    public final void setLeftImageButton(Function1<? super ImageButton, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ImageButton imageButton = getBinding().toolbarIconLeft;
        Intrinsics.checkNotNullExpressionValue(imageButton, "toolbarIconLeft");
        setImageButton(imageButton, builder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setNavbarType(final NavbarType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof NavbarType.Back) {
            setVisibility(0);
            ImageButton imageButton = getBinding().toolbarIconLeft;
            NavbarType.Back back = (NavbarType.Back) type;
            imageButton.setVisibility(back.getShowBackIcon() ? 0 : 4);
            imageButton.setClickable(back.getShowBackIcon());
            getBinding().toolbarIconLeft.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.components.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HKDLToolbar.setNavbarType$lambda$1(type, this, view);
                }
            });
            getBinding().toolbarTitle.setText(back.getTitle());
            return;
        }
        if (!(type instanceof NavbarType.Close)) {
            if (!Intrinsics.areEqual(type, NavbarType.None.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            setVisibility(8);
        } else {
            setVisibility(0);
            getBinding().toolbarIconLeft.setImageDrawable(androidx.core.content.a.getDrawable(getContext(), R.drawable.ic_close));
            getBinding().toolbarIconLeft.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.components.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HKDLToolbar.setNavbarType$lambda$2(type, this, view);
                }
            });
            getBinding().toolbarTitle.setText(((NavbarType.Close) type).getTitle());
        }
    }

    public final void setRightImageButton(Function1<? super ImageButton, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ImageButton imageButton = getBinding().toolbarIconRight;
        Intrinsics.checkNotNullExpressionValue(imageButton, "toolbarIconRight");
        setImageButton(imageButton, builder);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HKDLToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HKDLToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode()) {
            View.inflate(context, R.layout.hkdl_toolbar, this);
            return;
        }
        HkdlToolbarBinding hkdlToolbarBindingInflate = HkdlToolbarBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(hkdlToolbarBindingInflate, "inflate(...)");
        setBinding(hkdlToolbarBindingInflate);
        TextView textView = getBinding().toolbarTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "toolbarTitle");
        ViewKt.setAutoBold(textView);
    }

    public /* synthetic */ HKDLToolbar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
