package co.ujet.android.ui.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UjetProgressBar.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lco/ujet/android/ui/widgets/UjetProgressBar;", "Landroid/widget/ProgressBar;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "customSpinnerDrawable", "Landroid/graphics/drawable/Drawable;", "setColorFilter", "", "colorFilter", "Landroid/graphics/ColorFilter;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UjetProgressBar extends ProgressBar {
    private Drawable customSpinnerDrawable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public UjetProgressBar(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UjetProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Integer spinnerDrawableRes = ((Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class)).getSpinnerDrawableRes();
        if (spinnerDrawableRes != null) {
            try {
                Drawable drawable = ContextCompat.getDrawable(context, spinnerDrawableRes.intValue());
                if (drawable != null) {
                    this.customSpinnerDrawable = drawable;
                    setIndeterminateDrawable(drawable);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Resources.NotFoundException e) {
                Logger.INSTANCE.w(e, e.getMessage(), new Object[0]);
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public /* synthetic */ UjetProgressBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.customSpinnerDrawable == null) {
            getIndeterminateDrawable().setColorFilter(colorFilter);
        }
    }
}
