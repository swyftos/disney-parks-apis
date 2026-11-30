package co.ujet.android.ui.picker;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.LocaleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.ui.R;
import co.ujet.android.ui.button.FancyButton;
import com.braze.models.FeatureFlag;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Picker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 N2\u00020\u0001:\u0002NOB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u00020\"H\u0002J\u0012\u0010$\u001a\u00020\"2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010%\u001a\u00020\"2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010&\u001a\u00020\u001eH\u0002J\u0010\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0002J\u0012\u0010)\u001a\u00020\"2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020.H\u0016JL\u00100\u001a\u00020\"2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\n\b\u0002\u00104\u001a\u0004\u0018\u0001032\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u00108\u001a\u00020\fJ\u0010\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020\tH\u0002J\b\u0010;\u001a\u00020\"H\u0002J\u000e\u0010<\u001a\u00020\"2\u0006\u0010:\u001a\u00020\tJ\u000e\u0010=\u001a\u00020\"2\u0006\u0010:\u001a\u00020\tJ\b\u0010>\u001a\u00020\"H\u0002J\u001e\u0010?\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001e0AH\u0002J0\u0010?\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0A2\u0006\u0010B\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0002J*\u0010?\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u0010\u0010@\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010A2\u0006\u0010\u001c\u001a\u00020\tH\u0002J\u000e\u0010C\u001a\u00020\"2\u0006\u0010D\u001a\u00020\fJ\u0010\u0010E\u001a\u00020\"2\b\u0010F\u001a\u0004\u0018\u00010\u0019J\u000e\u0010G\u001a\u00020\"2\u0006\u0010:\u001a\u00020\tJ\u0018\u0010H\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u00101\u001a\u0004\u0018\u00010\u000fJ\b\u0010I\u001a\u00020\"H\u0002J\u0010\u0010J\u001a\u00020\"2\b\u0010K\u001a\u0004\u0018\u00010LJ\b\u0010M\u001a\u00020\"H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lco/ujet/android/ui/picker/Picker;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "announcedContent", "", "backgroundColorPanel", "bottomSeparator", "Landroid/view/View;", "colorTextCenterListView", "colorTextNoCenterListView", "hiddenPanelView", "isPanelShown", "()Z", "nextView", "pickerListView", "Lco/ujet/android/ui/picker/PickerListView;", "pickerListener", "Lco/ujet/android/ui/picker/Picker$PickerItemClickListener;", "pickerUISettings", "Lco/ujet/android/ui/picker/PickerSettings;", "position", "previousPickerViewContent", "", "separatorColor", "topSeparator", "clearResources", "", "createEditModeView", "createView", "getAttributes", "getFocusedPickerViewContent", "getPixelSize", "dimenResId", "onInitializeAccessibilityNodeInfo", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "onRestoreInstanceState", "state", "Landroid/os/Parcelable;", "onSaveInstanceState", "registerGlobalLayoutListener", "view", "titleView", "Landroid/widget/TextView;", "descriptionView", "nextButton", "Lco/ujet/android/ui/button/FancyButton;", "pickerView", "isLandScapeModeEnabled", "setBackgroundColorPanel", "color", "setBackgroundPanel", "setColorTextCenter", "setColorTextNoCenter", "setFocusedPickerItemContent", "setItems", OnBoardMetricsAnalyticsConstants.ITEMS, "", "which", "setNestedScrollable", FeatureFlag.PROPERTIES_TYPE_BOOLEAN, "setOnClickItemPickerListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setSeparatorColor", "setSettings", "setTextColorsListView", "setTypeFace", "typeface", "Landroid/graphics/Typeface;", "showPanelPicker", "Companion", "PickerItemClickListener", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class Picker extends RelativeLayout {
    private static final int EMPTY_ROWS_COUNT = 2;
    private static final int VIEW_TOP_BOTTOM_COUNT = 2;
    private boolean announcedContent;
    private int backgroundColorPanel;
    private View bottomSeparator;
    private int colorTextCenterListView;
    private int colorTextNoCenterListView;
    private View hiddenPanelView;
    private View nextView;
    private PickerListView pickerListView;
    private PickerItemClickListener pickerListener;
    private PickerSettings pickerUISettings;
    private int position;
    private String previousPickerViewContent;
    private int separatorColor;
    private View topSeparator;
    private static final String LOG_TAG = Picker.class.getSimpleName();

    /* JADX INFO: compiled from: Picker.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lco/ujet/android/ui/picker/Picker$PickerItemClickListener;", "", "getLanguageCode", "", "languageName", "onCenterItemChanged", "", "position", "", "onItemClickPicker", "which", "valueResult", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface PickerItemClickListener {
        String getLanguageCode(String languageName);

        void onCenterItemChanged(int position);

        void onItemClickPicker(int which, int position, String valueResult);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Picker(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode()) {
            createEditModeView();
        } else {
            createView(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Picker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode()) {
            createEditModeView();
        } else {
            createView(attributeSet);
            getAttributes(attributeSet);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Picker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode()) {
            createEditModeView();
        } else {
            createView(attributeSet);
            getAttributes(attributeSet);
        }
    }

    private final void createEditModeView() {
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.ujet_picker, (ViewGroup) this, true);
    }

    private final void createView(AttributeSet attrs) {
        PickerListView pickerListView;
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.ujet_picker, (ViewGroup) this, true);
        this.hiddenPanelView = viewInflate.findViewById(R.id.hidden_panel);
        View viewFindViewById = viewInflate.findViewById(R.id.picker_ui_listview);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type co.ujet.android.ui.picker.PickerListView");
        this.pickerListView = (PickerListView) viewFindViewById;
        int i = getContext().getResources().getDisplayMetrics().heightPixels / 2;
        int pixelSize = i - (getPixelSize(R.dimen.ujet_picker_height) * 3);
        if (!AccessibilityUtil.INSTANCE.isBackButtonClicked() && (pickerListView = this.pickerListView) != null) {
            pickerListView.setPadding(0, i, 0, pixelSize);
        }
        this.topSeparator = viewInflate.findViewById(R.id.tv_top_separator);
        this.bottomSeparator = viewInflate.findViewById(R.id.tv_bottom_separator);
    }

    public static /* synthetic */ void registerGlobalLayoutListener$default(Picker picker, RelativeLayout relativeLayout, TextView textView, TextView textView2, FancyButton fancyButton, View view, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            relativeLayout = null;
        }
        if ((i & 2) != 0) {
            textView = null;
        }
        if ((i & 4) != 0) {
            textView2 = null;
        }
        if ((i & 8) != 0) {
            fancyButton = null;
        }
        if ((i & 16) != 0) {
            view = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        picker.registerGlobalLayoutListener(relativeLayout, textView, textView2, fancyButton, view, z);
    }

    public final void registerGlobalLayoutListener(final RelativeLayout view, final TextView titleView, final TextView descriptionView, final FancyButton nextButton, final View pickerView, boolean isLandScapeModeEnabled) {
        int pixelSize;
        if (isLandScapeModeEnabled) {
            pixelSize = getPixelSize(R.dimen.ujet_picker_white_background_start_end_margin_landscape);
        } else {
            pixelSize = getPixelSize(R.dimen.ujet_picker_white_background_start_end_margin);
        }
        ViewGroup.LayoutParams layoutParams = pickerView != null ? pickerView.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMarginStart(pixelSize);
        }
        if (layoutParams2 != null) {
            layoutParams2.setMarginEnd(pixelSize);
        }
        if (AccessibilityUtil.INSTANCE.isBackButtonClicked() && pickerView != null) {
            pickerView.setVisibility(4);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.ui.picker.Picker.registerGlobalLayoutListener.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                RelativeLayout relativeLayout;
                int pixelSize2 = Picker.this.getPixelSize(R.dimen.ujet_picker_height);
                int pixelSize3 = Picker.this.getPixelSize(R.dimen.ujet_picker_white_background_top_bottom_margin) * 2;
                int pixelSize4 = Picker.this.getPixelSize(R.dimen.ujet_picker_title_top_margin) + Picker.this.getPixelSize(R.dimen.ujet_picker_description_top_margin) + Picker.this.getPixelSize(R.dimen.ujet_picker_next_button_bottom_margin);
                RelativeLayout relativeLayout2 = view;
                int height = relativeLayout2 != null ? relativeLayout2.getHeight() - pixelSize3 : 0;
                TextView textView = titleView;
                int height2 = textView != null ? textView.getHeight() : 0;
                TextView textView2 = descriptionView;
                int height3 = textView2 != null ? textView2.getHeight() : 0;
                FancyButton fancyButton = nextButton;
                int height4 = fancyButton != null ? fancyButton.getHeight() : 0;
                View view2 = pickerView;
                int height5 = view2 != null ? view2.getHeight() : 0;
                int i = height2 + height3 + pixelSize2 + height4 + pixelSize4;
                if (height < i && (relativeLayout = view) != null) {
                    relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, i + pixelSize3));
                }
                int iCeil = (int) Math.ceil((height5 - pixelSize2) / 2);
                if (iCeil < 0) {
                    iCeil = 0;
                }
                PickerListView pickerListView = Picker.this.pickerListView;
                if (pickerListView != null) {
                    pickerListView.setPadding(0, iCeil, 0, iCeil);
                }
                Picker.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    public final void setNestedScrollable(boolean z) {
        PickerListView pickerListView = this.pickerListView;
        if (pickerListView == null) {
            return;
        }
        pickerListView.setNestedScrollingEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPixelSize(int dimenResId) {
        return getResources().getDimensionPixelSize(dimenResId);
    }

    private final void getAttributes(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.UjetPickerUI, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…eable.UjetPickerUI, 0, 0)");
        try {
            this.backgroundColorPanel = typedArrayObtainStyledAttributes.getColor(R.styleable.UjetPickerUI_backgroundColor, ContextCompat.getColor(getContext(), R.color.ujet_background));
            this.colorTextCenterListView = typedArrayObtainStyledAttributes.getColor(R.styleable.UjetPickerUI_textCenterColor, ContextCompat.getColor(getContext(), R.color.ujet_primary));
            this.colorTextNoCenterListView = typedArrayObtainStyledAttributes.getColor(R.styleable.UjetPickerUI_textNoCenterColor, ContextCompat.getColor(getContext(), R.color.ujet_disabled));
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.UjetPickerUI_entries, -1);
            if (resourceId != -1) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                String[] stringArray = getResources().getStringArray(resourceId);
                Intrinsics.checkNotNullExpressionValue(stringArray, "resources.getStringArray(idItems)");
                setItems(context, ArraysKt.asList(stringArray));
            }
        } catch (Exception e) {
            LogInstrumentation.e(LOG_TAG, "Error while creating the view PickerUI: " + e.getMessage());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final void setBackgroundColorPanel(int color) {
        this.backgroundColorPanel = color;
    }

    private final void setTextColorsListView() {
        setColorTextCenter(this.colorTextCenterListView);
        setColorTextNoCenter(this.colorTextNoCenterListView);
    }

    private final boolean isPanelShown() {
        View view = this.hiddenPanelView;
        return view != null && view.getVisibility() == 0;
    }

    private final void setItems(Context context, List<String> items) {
        setItems(context, items, 0, items.size() / 2);
    }

    private final void setItems(Context context, List<String> items, int position) {
        if (items == null) {
            return;
        }
        setItems(context, items, 0, position);
    }

    private final void setItems(Context context, List<String> items, int which, int position) {
        PickerListView pickerListView = this.pickerListView;
        if (pickerListView != null) {
            pickerListView.setItems(context, CollectionsKt.filterNotNull(items), which, position);
        }
        setTextColorsListView();
    }

    public final void setColorTextCenter(int color) {
        PickerAdapter pickerUIAdapter;
        if (this.pickerListView != null) {
            try {
                color = ContextCompat.getColor(getContext(), color);
            } catch (Resources.NotFoundException unused) {
            }
            this.colorTextCenterListView = color;
            PickerListView pickerListView = this.pickerListView;
            if (pickerListView == null || (pickerUIAdapter = pickerListView.getPickerUIAdapter()) == null) {
                return;
            }
            pickerUIAdapter.setColorTextCenter(color);
        }
    }

    public final void setColorTextNoCenter(int color) {
        PickerAdapter pickerUIAdapter;
        if (this.pickerListView != null) {
            try {
                color = ContextCompat.getColor(getContext(), color);
            } catch (Resources.NotFoundException unused) {
            }
            this.colorTextNoCenterListView = color;
            PickerListView pickerListView = this.pickerListView;
            if (pickerListView == null || (pickerUIAdapter = pickerListView.getPickerUIAdapter()) == null) {
                return;
            }
            pickerUIAdapter.setColorTextNoCenter(color);
        }
    }

    public final void setTypeFace(Typeface typeface) {
        PickerAdapter pickerUIAdapter;
        PickerListView pickerListView = this.pickerListView;
        if (pickerListView == null || (pickerUIAdapter = pickerListView.getPickerUIAdapter()) == null) {
            return;
        }
        pickerUIAdapter.setTypeFace(typeface);
    }

    public final void setSeparatorColor(int color) {
        try {
            color = ContextCompat.getColor(getContext(), color);
        } catch (Resources.NotFoundException unused) {
        }
        this.separatorColor = color;
        View view = this.topSeparator;
        if (view != null) {
            view.setBackgroundColor(color);
        }
        View view2 = this.bottomSeparator;
        if (view2 != null) {
            view2.setBackgroundColor(color);
        }
    }

    private final void showPanelPicker() {
        PickerAdapter pickerUIAdapter;
        View view = this.hiddenPanelView;
        if (view != null) {
            view.setVisibility(0);
        }
        setBackgroundPanel();
        PickerListView pickerListView = this.pickerListView;
        if (pickerListView != null && (pickerUIAdapter = pickerListView.getPickerUIAdapter()) != null) {
            pickerUIAdapter.handleSelectEvent(this.position + 2);
        }
        PickerListView pickerListView2 = this.pickerListView;
        if (pickerListView2 != null) {
            pickerListView2.setSelection(this.position);
        }
    }

    private final void setBackgroundPanel() {
        int color;
        try {
            color = ContextCompat.getColor(getContext(), this.backgroundColorPanel);
        } catch (Resources.NotFoundException unused) {
            color = this.backgroundColorPanel;
        }
        View view = this.hiddenPanelView;
        if (view != null) {
            view.setBackgroundColor(color);
        }
    }

    public final void setOnClickItemPickerListener(PickerItemClickListener listener) {
        this.pickerListener = listener;
        PickerListView pickerListView = this.pickerListView;
        if (pickerListView != null) {
            pickerListView.setOnClickItemPickerUIListener(new PickerListView.PickerUIItemClickListener() { // from class: co.ujet.android.ui.picker.Picker.setOnClickItemPickerListener.1
                @Override // co.ujet.android.ui.picker.PickerListView.PickerUIItemClickListener
                public void onItemClickItemPickerUI(int which, int position, String valueResult) {
                    if (Picker.this.pickerListener != null) {
                        Picker.this.position = position;
                        Picker.this.announcedContent = false;
                        Picker.this.setFocusedPickerItemContent();
                        PickerItemClickListener pickerItemClickListener = Picker.this.pickerListener;
                        if (pickerItemClickListener == null || valueResult == null) {
                            return;
                        }
                        pickerItemClickListener.onItemClickPicker(which, position, valueResult);
                        return;
                    }
                    throw new IllegalStateException("You must assign a valid PickerUI.PickerUIItemClickListener first!");
                }

                @Override // co.ujet.android.ui.picker.PickerListView.PickerUIItemClickListener
                public void onCenterItemChanged(int position) {
                    if (Picker.this.pickerListener != null) {
                        PickerItemClickListener pickerItemClickListener = Picker.this.pickerListener;
                        if (pickerItemClickListener != null) {
                            pickerItemClickListener.onCenterItemChanged(position);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("You must assign a valid PickerUI.PickerUIItemClickListener first!");
                }
            });
        }
    }

    public final void setSettings(PickerSettings pickerUISettings, View view) {
        Intrinsics.checkNotNullParameter(pickerUISettings, "pickerUISettings");
        this.pickerUISettings = pickerUISettings;
        setColorTextCenter(pickerUISettings.getColorTextCenter());
        setColorTextNoCenter(pickerUISettings.getColorTextNoCenter());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        setItems(context, pickerUISettings.getItems(), pickerUISettings.getPosition());
        setBackgroundColorPanel(pickerUISettings.getBackgroundColor());
        this.position = pickerUISettings.getPosition();
        showPanelPicker();
        setSeparatorColor(pickerUISettings.getSeparatorColor());
        this.nextView = view;
        String focusedPickerViewContent = getFocusedPickerViewContent();
        this.previousPickerViewContent = focusedPickerViewContent;
        setContentDescription(focusedPickerViewContent);
    }

    public final void clearResources() {
        this.nextView = null;
    }

    private final String getFocusedPickerViewContent() {
        List<String> items;
        PickerSettings pickerSettings;
        List<String> items2;
        List<String> items3;
        int i = this.position;
        PickerSettings pickerSettings2 = this.pickerUISettings;
        Integer numValueOf = null;
        String str = (i >= ((pickerSettings2 == null || (items3 = pickerSettings2.getItems()) == null) ? 0 : items3.size()) || (pickerSettings = this.pickerUISettings) == null || (items2 = pickerSettings.getItems()) == null) ? null : items2.get(this.position);
        if (str == null) {
            return "";
        }
        int i2 = this.position + 1;
        PickerSettings pickerSettings3 = this.pickerUISettings;
        if (pickerSettings3 != null && (items = pickerSettings3.getItems()) != null) {
            numValueOf = Integer.valueOf(items.size());
        }
        String str2 = str + " picker item adjustable " + i2 + " of " + numValueOf + " use two fingers to swipe up or down to adjust";
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setFocusedPickerItemContent() {
        List<String> items;
        List<String> items2;
        PickerSettings pickerSettings = this.pickerUISettings;
        Integer numValueOf = null;
        String str = (pickerSettings == null || (items2 = pickerSettings.getItems()) == null) ? null : items2.get(this.position);
        PickerItemClickListener pickerItemClickListener = this.pickerListener;
        String languageCode = pickerItemClickListener != null ? pickerItemClickListener.getLanguageCode(str) : null;
        if (str != null) {
            int i = this.position + 1;
            PickerSettings pickerSettings2 = this.pickerUISettings;
            if (pickerSettings2 != null && (items = pickerSettings2.getItems()) != null) {
                numValueOf = Integer.valueOf(items.size());
            }
            CharSequence charSequence = str + " " + i + " of " + numValueOf;
            PickerListView pickerListView = this.pickerListView;
            if (pickerListView != null) {
                if (languageCode != null && languageCode.length() != 0) {
                    LocaleSpan localeSpan = new LocaleSpan(Locale.forLanguageTag(languageCode));
                    SpannableString spannableString = new SpannableString(charSequence);
                    spannableString.setSpan(localeSpan, 0, str.length(), 18);
                    charSequence = spannableString;
                }
                pickerListView.setContentDescription(charSequence);
            }
            PickerListView pickerListView2 = this.pickerListView;
            if (pickerListView2 != null) {
                pickerListView2.sendAccessibilityEvent(4);
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        String focusedPickerViewContent = getFocusedPickerViewContent();
        boolean zAreEqual = Intrinsics.areEqual(focusedPickerViewContent, this.previousPickerViewContent);
        View view = this.nextView;
        if (!Intrinsics.areEqual(view != null ? Boolean.valueOf(view.isAccessibilityFocused()) : null, Boolean.TRUE) || zAreEqual || this.announcedContent) {
            return;
        }
        setContentDescription(focusedPickerViewContent);
        this.announcedContent = true;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("stateSettings", this.pickerUISettings);
        bundle.putBoolean("stateIsPanelShown", isPanelShown());
        PickerListView pickerListView = this.pickerListView;
        bundle.putInt("statePosition", pickerListView != null ? pickerListView.getItemInListCenter() : 0);
        return bundle;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof Bundle) {
            try {
                Parcelable parcelable = ((Bundle) state).getParcelable("instanceState");
                try {
                    PickerSettings pickerSettings = (PickerSettings) ((Bundle) state).getParcelable("stateSettings");
                    if (pickerSettings != null) {
                        int i = ((Bundle) state).getInt("statePosition", 0);
                        pickerSettings.setPosition(i);
                        PickerListView pickerListView = this.pickerListView;
                        if (pickerListView != null) {
                            pickerListView.setLastPositionBeforeConfigChanged(i + 2);
                        }
                        setSettings(pickerSettings, null);
                    }
                    if (((Bundle) state).getBoolean("stateIsPanelShown")) {
                        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.ui.picker.Picker.onRestoreInstanceState.1
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public void onGlobalLayout() {
                                Picker.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            }
                        });
                    }
                } catch (Exception unused) {
                }
                state = parcelable;
            } catch (Exception unused2) {
            }
        }
        super.onRestoreInstanceState(state);
    }
}
