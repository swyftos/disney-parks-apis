package com.go.disney.disneycruise.widget;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.app.navigation.SystemBarScrims;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ContentLoadingDialog extends Dialog {
    private static final long LOADING_MIN_SHOW_TIME = TimeUnit.SECONDS.toMillis(1);
    private View container;
    private int customBottomMargin;
    private View divider;
    private HeaderView headerView;
    private ProgressWheel loaderWheel;
    private TextView messageTextView;
    private long timeWhenShown;

    public enum Position {
        CENTER,
        BOTTOM,
        BOTTOM_CUSTOM_MARGIN
    }

    public ContentLoadingDialog(Context context) {
        super(context, R$style.AppTheme_Polaris_NoActionBar_Transparent);
        setContentView(R$layout.view_screen_loader);
        this.customBottomMargin = 0;
        this.messageTextView = (TextView) findViewById(R$id.screen_loader_message_textView);
        this.loaderWheel = findViewById(R$id.screen_loader_wheel);
        this.container = findViewById(R$id.screen_loader_container);
        this.headerView = (HeaderView) findViewById(R$id.screen_loader_header);
        this.divider = findViewById(R$id.divider);
        applyEdgeToEdgeInsets();
    }

    private void applyEdgeToEdgeInsets() {
        Window window;
        if (Build.VERSION.SDK_INT >= 36 && (window = getWindow()) != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            window.setLayout(-1, -1);
        }
    }

    public void setSpinnerColor(int i) {
        this.loaderWheel.setSpinnerColor(i);
    }

    public void setMessage(int i) {
        this.messageTextView.setText(i);
    }

    public void setMessage(CharSequence charSequence) {
        this.messageTextView.setText(charSequence);
    }

    public void setPosition(Position position) {
        View view = this.container;
        if (view instanceof ConstraintLayout) {
            setPositionConstraint((ConstraintLayout) view, position);
        } else if (view instanceof RelativeLayout) {
            setPositionRelative(position);
        }
    }

    private void setPositionConstraint(ConstraintLayout constraintLayout, Position position) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        int i = R$id.screen_loader_wheel;
        int i2 = R$id.screen_loader_message_textView;
        int i3 = AnonymousClass2.$SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position[position.ordinal()];
        if (i3 == 2) {
            constraintSet.clear(i, 3);
            constraintSet.connect(i, 4, 0, 4);
            constraintSet.setMargin(i, 4, 0);
        } else if (i3 != 3) {
            constraintSet.connect(i2, 3, 0, 3);
            constraintSet.connect(i2, 4, i, 3);
            constraintSet.setVerticalChainStyle(i2, 2);
            constraintSet.setVerticalBias(i2, getScreenLoaderVerticalBias());
            constraintSet.connect(i, 3, i2, 4);
            constraintSet.connect(i, 4, 0, 4);
            constraintSet.setMargin(i, 4, 0);
        } else {
            constraintSet.clear(i, 3);
            constraintSet.connect(i, 4, 0, 4);
            constraintSet.setMargin(i, 4, this.customBottomMargin);
        }
        constraintSet.applyTo(constraintLayout);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.widget.ContentLoadingDialog$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position;

        static {
            int[] iArr = new int[Position.values().length];
            $SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position = iArr;
            try {
                iArr[Position.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position[Position.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position[Position.BOTTOM_CUSTOM_MARGIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void setPositionRelative(Position position) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.loaderWheel.getLayoutParams();
        int i = AnonymousClass2.$SwitchMap$com$go$disney$disneycruise$widget$ContentLoadingDialog$Position[position.ordinal()];
        if (i == 2) {
            layoutParams.addRule(12);
        } else if (i != 3) {
            layoutParams.addRule(13);
        } else {
            layoutParams.addRule(12);
            layoutParams.setMargins(0, 0, 0, this.customBottomMargin);
        }
        this.loaderWheel.setLayoutParams(layoutParams);
    }

    private float getScreenLoaderVerticalBias() {
        TypedValue typedValue = new TypedValue();
        getContext().getResources().getValue(R$dimen.screen_loader_vertical_bias, typedValue, true);
        return typedValue.getFloat();
    }

    public void setCustomBottomMargin(int i) {
        this.customBottomMargin = i;
    }

    public void setTransparent() {
        this.container.setBackgroundColor(getContext().getResources().getColor(R.color.transparent));
    }

    @Override // android.app.Dialog
    public void show() {
        if (Build.VERSION.SDK_INT >= 36) {
            SystemBarScrims.applyDialogSystemBarScrims(this, ContextCompat.getColor(getContext(), R$color.primary), -16777216);
            ViewCompat.requestApplyInsets(this.container);
        }
        super.show();
        this.timeWhenShown = SystemClock.elapsedRealtime();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            this.container.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.widget.ContentLoadingDialog.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ContentLoadingDialog.super.getWindow() == null || ContentLoadingDialog.super.getWindow().getDecorView() == null || ContentLoadingDialog.super.getWindow().getDecorView().getParent() == null) {
                        return;
                    }
                    ContentLoadingDialog.super.dismiss();
                }
            }, LOADING_MIN_SHOW_TIME + (this.timeWhenShown - SystemClock.elapsedRealtime()));
        }
    }

    public void instantDismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }

    public void setBackgroundColor(int i) {
        this.container.setBackgroundColor(getContext().getResources().getColor(i));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void showHeader(boolean z) {
        this.headerView.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setHeaderBackgroundColor(int i) {
        this.headerView.setBackgroundColor(getContext().getResources().getColor(i));
    }

    public void setHeaderTitle(int i) {
        this.headerView.setText(i);
    }

    public void setHeaderTitle(String str) {
        this.headerView.setText(str);
    }

    public void setHeaderTextAppearance(int i) {
        this.headerView.setTextAppearance(i);
    }

    public void setUpNavigationButtonAsCloseButton(boolean z) {
        this.headerView.setUpNavigationButtonEnabled(z);
        this.headerView.setUpNavigationButtonAsCloseButton(z);
    }

    public void setUpNavigationButtonColor(ColorStateList colorStateList) {
        this.headerView.setUpNavigationButtonColor(colorStateList);
    }

    public void setOnUpNavigationButtonClickListener(View.OnClickListener onClickListener) {
        this.headerView.setOnUpNavigationButtonClickListener(onClickListener);
    }

    public void enableDivider(boolean z) {
        this.divider.setVisibility(z ? 0 : 8);
    }

    public void applyTopInsetToHeader() {
        ConstraintLayout constraintLayout;
        if (Build.VERSION.SDK_INT >= 36 && (constraintLayout = this.headerView) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(constraintLayout, new OnApplyWindowInsetsListener() { // from class: com.go.disney.disneycruise.widget.ContentLoadingDialog$$ExternalSyntheticLambda0
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return ContentLoadingDialog.m1738$r8$lambda$4P2tLUPh5wYjaHjJzl90egAzWw(view, windowInsetsCompat);
                }
            });
            ViewCompat.requestApplyInsets(this.headerView);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$4P2tLUPh5wYjaHj-Jzl90egAzWw, reason: not valid java name */
    public static /* synthetic */ WindowInsetsCompat m1738$r8$lambda$4P2tLUPh5wYjaHjJzl90egAzWw(View view, WindowInsetsCompat windowInsetsCompat) {
        int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).top;
        view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), view.getPaddingBottom());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.height != -2) {
            layoutParams.height = view.getContext().getResources().getDimensionPixelSize(R$dimen.content_loading_dialog_header_height) + i;
            view.setLayoutParams(layoutParams);
        }
        return WindowInsetsCompat.CONSUMED;
    }
}
