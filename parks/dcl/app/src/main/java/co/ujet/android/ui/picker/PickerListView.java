package co.ujet.android.ui.picker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.ui.R;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PickerListView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001)B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0018\u0010 \u001a\u00020\u001f2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002J\u001a\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u00072\b\b\u0002\u0010#\u001a\u00020\u001cH\u0002J,\u0010$\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0007H\u0002J\u0010\u0010'\u001a\u00020\u001f2\b\u0010(\u001a\u0004\u0018\u00010\u001aR\u0011\u0010\t\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lco/ujet/android/ui/picker/PickerListView;", "Landroid/widget/ListView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "itemInListCenter", "getItemInListCenter", "()I", OnBoardMetricsAnalyticsConstants.ITEMS, "", "", "lastPositionBeforeConfigChanged", "getLastPositionBeforeConfigChanged", "setLastPositionBeforeConfigChanged", "(I)V", "lastPositionNotified", "<set-?>", "Lco/ujet/android/ui/picker/PickerAdapter;", "pickerUIAdapter", "getPickerUIAdapter", "()Lco/ujet/android/ui/picker/PickerAdapter;", "pickerUIItemClickListener", "Lco/ujet/android/ui/picker/PickerListView$PickerUIItemClickListener;", "scrollEnabled", "", "which", "createEditModeView", "", "init", "selectListItem", "position", "notify", "setItems", "idRequestPickerUI", "setNewPositionCenter", "setOnClickItemPickerUIListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "PickerUIItemClickListener", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPickerListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerListView.kt\nco/ujet/android/ui/picker/PickerListView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
public final class PickerListView extends ListView {
    private List<String> items;
    private int lastPositionBeforeConfigChanged;
    private int lastPositionNotified;
    private PickerAdapter pickerUIAdapter;
    private PickerUIItemClickListener pickerUIItemClickListener;
    private boolean scrollEnabled;
    private int which;

    /* JADX INFO: compiled from: PickerListView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\"\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, d2 = {"Lco/ujet/android/ui/picker/PickerListView$PickerUIItemClickListener;", "", "onCenterItemChanged", "", "position", "", "onItemClickItemPickerUI", "which", "valueResult", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface PickerUIItemClickListener {
        void onCenterItemChanged(int position);

        void onItemClickItemPickerUI(int which, int position, String valueResult);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PickerListView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PickerListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PickerListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PickerListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode()) {
            createEditModeView(context);
        } else {
            init(this.items);
        }
    }

    public final PickerAdapter getPickerUIAdapter() {
        return this.pickerUIAdapter;
    }

    public final int getLastPositionBeforeConfigChanged() {
        return this.lastPositionBeforeConfigChanged;
    }

    public final void setLastPositionBeforeConfigChanged(int i) {
        this.lastPositionBeforeConfigChanged = i;
    }

    private final void createEditModeView(Context context) {
        String[] strArr = new String[10];
        for (int i = 0; i < 10; i++) {
            strArr[i] = "item " + i;
        }
        List listAsList = ArraysKt.asList(strArr);
        PickerAdapter pickerAdapter = new PickerAdapter(context, R.layout.ujet_picker_item, listAsList, listAsList.size() / 2);
        this.pickerUIAdapter = pickerAdapter;
        setAdapter((ListAdapter) pickerAdapter);
        setSelection(listAsList.size() / 2);
    }

    private final void init(List<String> items) {
        this.items = items;
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.ui.picker.PickerListView.init.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                PickerListView.this.scrollEnabled = true;
                PickerListView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        setOnScrollListener(new AbsListView.OnScrollListener() { // from class: co.ujet.android.ui.picker.PickerListView.init.2
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView view, int scrollState) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (scrollState == 0) {
                    PickerListView.selectListItem$default(PickerListView.this, RangesKt.coerceAtLeast(0, PickerListView.this.getItemInListCenter()), false, 2, null);
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (PickerListView.this.scrollEnabled) {
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(0, PickerListView.this.getItemInListCenter());
                    PickerUIItemClickListener pickerUIItemClickListener = PickerListView.this.pickerUIItemClickListener;
                    if (pickerUIItemClickListener != null) {
                        pickerUIItemClickListener.onCenterItemChanged(iCoerceAtLeast);
                    }
                }
            }
        });
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, this, null, null, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.ui.picker.PickerListView.init.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                int selectedItemPosition = PickerListView.this.getSelectedItemPosition();
                if (selectedItemPosition != -1) {
                    PickerListView.this.setNewPositionCenter(selectedItemPosition);
                    AdapterView.OnItemClickListener onItemClickListener = PickerListView.this.getOnItemClickListener();
                    if (onItemClickListener != null) {
                        PickerListView pickerListView = PickerListView.this;
                        View childAt = pickerListView.getChildAt(selectedItemPosition - pickerListView.getFirstVisiblePosition());
                        ListAdapter adapter = PickerListView.this.getAdapter();
                        onItemClickListener.onItemClick(pickerListView, childAt, selectedItemPosition, adapter != null ? adapter.getItemId(selectedItemPosition) : -1L);
                    }
                }
                return Boolean.TRUE;
            }
        }, null, null, 222, null);
        setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: co.ujet.android.ui.picker.PickerListView$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                PickerListView.init$lambda$0(this.f$0, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(PickerListView this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setNewPositionCenter(i);
    }

    public final void setItems(Context context, List<String> items, int idRequestPickerUI, int position) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.which = idRequestPickerUI;
        PickerAdapter pickerAdapter = new PickerAdapter(context, R.layout.ujet_picker_item, items, position);
        this.pickerUIAdapter = pickerAdapter;
        setAdapter((ListAdapter) pickerAdapter);
    }

    static /* synthetic */ void selectListItem$default(PickerListView pickerListView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        pickerListView.selectListItem(i, z);
    }

    private final void selectListItem(final int position, boolean notify) {
        setSelection(position);
        if (notify) {
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.ui.picker.PickerListView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PickerListView.selectListItem$lambda$2(this.f$0, position);
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectListItem$lambda$2(PickerListView this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PickerUIItemClickListener pickerUIItemClickListener = this$0.pickerUIItemClickListener;
        if (pickerUIItemClickListener == null) {
            throw new IllegalStateException("You must assign a valid PickerListView.PickerUIItemClickListener first!");
        }
        if (pickerUIItemClickListener != null) {
            try {
                int i2 = this$0.which;
                List<String> list = this$0.items;
                pickerUIItemClickListener.onItemClickItemPickerUI(i2, i, list != null ? list.get(i) : null);
            } catch (IndexOutOfBoundsException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNewPositionCenter(int position) {
        PickerAdapter pickerAdapter = this.pickerUIAdapter;
        if (pickerAdapter != null) {
            pickerAdapter.handleSelectEvent(position);
        }
        selectListItem$default(this, position - 2, false, 2, null);
    }

    public final int getItemInListCenter() {
        int iPointToPosition = this.lastPositionBeforeConfigChanged;
        if (iPointToPosition > 0) {
            this.lastPositionBeforeConfigChanged = 0;
        } else {
            iPointToPosition = pointToPosition(getWidth() / 2, getHeight() / 2);
        }
        if (iPointToPosition != -1 && iPointToPosition != this.lastPositionNotified) {
            this.lastPositionNotified = iPointToPosition;
            PickerAdapter pickerAdapter = this.pickerUIAdapter;
            if (pickerAdapter != null) {
                pickerAdapter.handleSelectEvent(iPointToPosition);
            }
        }
        return iPointToPosition - 2;
    }

    public final void setOnClickItemPickerUIListener(PickerUIItemClickListener listener) {
        this.pickerUIItemClickListener = listener;
    }
}
