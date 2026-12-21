package co.ujet.android.ui.picker;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.ui.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002+,B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\u0018\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\"\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0006J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0006J \u0010\"\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010#\u001a\u00020\u0013H\u0002J \u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002J\u0018\u0010(\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010)\u001a\u00020\u0006H\u0002J\u0010\u0010*\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lco/ujet/android/ui/picker/PickerAdapter;", "Landroid/widget/ArrayAdapter;", PickerAdapter.EMPTY_STRING, "context", "Landroid/content/Context;", "resource", PickerAdapter.EMPTY_STRING, "items", PickerAdapter.EMPTY_STRING, "position", "(Landroid/content/Context;ILjava/util/List;I)V", "centerPosition", "colorTextCenter", "colorTextNoCenter", "positionsNoClickables", "Landroid/util/SparseIntArray;", "typeFace", "Landroid/graphics/Typeface;", "addEmptyRows", PickerAdapter.EMPTY_STRING, "rawItems", "getCount", "getView", "Landroid/view/View;", "convertView", "parent", "Landroid/view/ViewGroup;", "handleSelectEvent", "isAutoAdjustTextEnabled", PickerAdapter.EMPTY_STRING, "isEnabled", "setColorTextCenter", "color", "setColorTextNoCenter", "setItems", "setPositonsNoClickables", "setTextItemStyle", "textItem", "Landroid/widget/TextView;", "textViewWidth", "setTextSize", "parentWidth", "setTypeFace", "Companion", "ViewHolder", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PickerAdapter extends ArrayAdapter<String> {
    private static final String EMPTY_STRING = "";
    private int centerPosition;
    private int colorTextCenter;
    private int colorTextNoCenter;
    private List<String> items;
    private final SparseIntArray positionsNoClickables;
    private Typeface typeFace;

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerAdapter(Context context, int i, List<String> list, int i2) {
        super(context, i, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "items");
        this.items = list;
        this.positionsNoClickables = new SparseIntArray(this.items.size());
        this.colorTextCenter = -1;
        this.colorTextNoCenter = -1;
        setItems(this.items, i2);
        setPositonsNoClickables();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (convertView == null) {
            Object systemService = parent.getContext().getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            convertView = ((LayoutInflater) systemService).inflate(R.layout.ujet_picker_item, parent, false);
            ViewHolder viewHolder = ViewHolder.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(convertView, "this");
            TextView textView = (TextView) viewHolder.get(convertView, R.id.tv_item);
            if (textView != null) {
                TextViewCompat.setTextAppearance(textView, R.style.Ujet_PickerUI_Center_Item);
            }
        }
        ViewHolder viewHolder2 = ViewHolder.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(convertView, "resultView");
        TextView textView2 = (TextView) viewHolder2.get(convertView, R.id.tv_item);
        if (textView2 == null) {
            return convertView;
        }
        String str = this.items.get(position);
        textView2.setText(str);
        if (Intrinsics.areEqual(str, EMPTY_STRING)) {
            convertView.setClickable(false);
            convertView.setFocusable(false);
            convertView.setEnabled(false);
            convertView.setImportantForAccessibility(2);
        } else {
            convertView.setEnabled(true);
        }
        if (textView2.getWidth() == 0) {
            convertView.measure(View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(parent.getHeight(), 1073741824));
            setTextItemStyle(textView2, position, (convertView.getMeasuredWidth() - convertView.getPaddingRight()) - convertView.getPaddingLeft());
            return convertView;
        }
        setTextItemStyle(textView2, position, textView2.getWidth());
        return convertView;
    }

    private final void setTextItemStyle(TextView textItem, int position, int textViewWidth) {
        int i;
        int i2 = R.style.Ujet_PickerUI_Small_Item;
        int i3 = this.colorTextNoCenter;
        int i4 = this.centerPosition;
        if (position == i4) {
            i2 = R.style.Ujet_PickerUI_Center_Item;
            i3 = this.colorTextCenter;
        } else {
            int i5 = position - 1;
            if (i5 == i4 || (i = position + 1) == i4) {
                i2 = R.style.Ujet_PickerUI_Near_Center_Item;
            } else if (i5 == i4 || i == i4) {
                i2 = R.style.Ujet_PickerUI_Far_Center_Item;
            }
        }
        TextViewCompat.setTextAppearance(textItem, i2);
        if (i3 != 0) {
            textItem.setTextColor(i3);
        }
        Typeface typeface = this.typeFace;
        if (typeface != null) {
            textItem.setTypeface(typeface);
        }
        if (isAutoAdjustTextEnabled()) {
            setTextSize(textItem, textViewWidth);
        }
    }

    private final boolean isAutoAdjustTextEnabled() {
        if (((Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class)).getStaticFontSizeInPickerView()) {
            return false;
        }
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return !resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context);
    }

    private final void setTextSize(TextView textItem, int parentWidth) {
        String string = textItem.getText().toString();
        if (textItem.getPaint().measureText(string) < parentWidth) {
            return;
        }
        int paddingLeft = (parentWidth - textItem.getPaddingLeft()) - textItem.getPaddingRight();
        float textSize = textItem.getTextSize();
        Paint paint = new Paint();
        paint.set(textItem.getPaint());
        float f = 2.0f;
        while (textSize - f > 0.5f) {
            float f2 = (textSize + f) / 2;
            paint.setTextSize(f2);
            if (paint.measureText(string) >= paddingLeft) {
                textSize = f2;
            } else {
                f = f2;
            }
        }
        textItem.setTextSize(0, f);
    }

    public final void setColorTextCenter(int color) {
        this.colorTextCenter = color;
    }

    public final void setColorTextNoCenter(int color) {
        this.colorTextNoCenter = color;
    }

    public final void setTypeFace(Typeface typeFace) {
        this.typeFace = typeFace;
    }

    private final void setItems(List<String> rawItems, int position) {
        addEmptyRows(rawItems);
        this.centerPosition = position != -1 ? 2 + position : 2;
    }

    public final void handleSelectEvent(int position) {
        this.centerPosition = position;
        notifyDataSetChanged();
    }

    private final void setPositonsNoClickables() {
        this.positionsNoClickables.put(0, 0);
        this.positionsNoClickables.put(1, 1);
        this.positionsNoClickables.put(this.items.size() - 2, this.items.size() - 2);
        this.positionsNoClickables.put(this.items.size() - 1, this.items.size() - 1);
    }

    private final void addEmptyRows(List<String> rawItems) {
        List listListOf = CollectionsKt.listOf(new String[]{EMPTY_STRING, EMPTY_STRING});
        ArrayList arrayList = new ArrayList();
        List list = listListOf;
        arrayList.addAll(list);
        arrayList.addAll(rawItems);
        arrayList.addAll(list);
        this.items = arrayList;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.items.size();
    }

    /* JADX INFO: compiled from: PickerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u0004\u0018\u0001H\u0004\"\n\b\u0000\u0010\u0004*\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lco/ujet/android/ui/picker/PickerAdapter$ViewHolder;", PickerAdapter.EMPTY_STRING, "()V", "get", "T", "Landroid/view/View;", "view", "id", PickerAdapter.EMPTY_STRING, "(Landroid/view/View;I)Landroid/view/View;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ViewHolder {
        public static final ViewHolder INSTANCE = new ViewHolder();

        private ViewHolder() {
        }

        public final <T extends View> T get(View view, int id) {
            Intrinsics.checkNotNullParameter(view, "view");
            SparseArray sparseArray = (SparseArray) view.getTag();
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                view.setTag(sparseArray);
            }
            T t = (T) sparseArray.get(id);
            if (t != null) {
                return t;
            }
            T t2 = (T) view.findViewById(id);
            sparseArray.put(id, t2);
            return t2;
        }
    }
}
