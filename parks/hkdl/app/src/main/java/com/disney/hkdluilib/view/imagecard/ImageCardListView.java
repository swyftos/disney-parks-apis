package com.disney.hkdluilib.view.imagecard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewImageCardListBinding;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.android.flexbox.FlexboxLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0007H\u0002J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002J\u0016\u0010\u0018\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdluilib/view/imagecard/ImageCardListView;", "Lcom/google/android/flexbox/FlexboxLayout;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdluilib/databinding/ViewImageCardListBinding;", "maxImageSize", "marginEnd", "getMargin", "", "marginRes", "bind", "imageCardListDisplayModel", "Lcom/disney/hkdluilib/view/imagecard/ImageCardListDisplayModel;", "setItemList", "list", "", "Lcom/disney/hkdluilib/view/imagecard/ImageCardDisplayModel;", "getTextCardNumber", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageCardListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageCardListView.kt\ncom/disney/hkdluilib/view/imagecard/ImageCardListView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n1573#2:121\n1604#2,4:122\n*S KotlinDebug\n*F\n+ 1 ImageCardListView.kt\ncom/disney/hkdluilib/view/imagecard/ImageCardListView\n*L\n84#1:121\n84#1:122,4\n*E\n"})
public final class ImageCardListView extends FlexboxLayout {
    public static final int $stable = 8;
    private ViewImageCardListBinding binding;
    private int marginEnd;
    private int maxImageSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageCardListView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void getMargin(int marginRes) {
        Object objValueOf;
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Integer.valueOf(getResources().getDimensionPixelSize(marginRes)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.decoration_10_dp));
        }
        this.marginEnd = ((Number) objValueOf).intValue();
    }

    private final int getTextCardNumber(List<ImageCardDisplayModel> list) {
        int size = list.size();
        int i = this.maxImageSize;
        if (size > i) {
            return size - i;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setItemList(List<ImageCardDisplayModel> list) {
        List<ImageCardDisplayModel> list2;
        List<ImageCardDisplayModel> listSubList;
        int size = list.size();
        int i = this.maxImageSize;
        boolean z = size > i;
        if (z) {
            list2 = list;
            listSubList = list2.subList(0, i);
        } else {
            list2 = list;
            listSubList = list2;
        }
        this.binding.container.removeAllViews();
        List<ImageCardDisplayModel> list3 = listSubList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        int i2 = 0;
        for (Object obj : list3) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FlexboxLayout flexboxLayout = this.binding.container;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageCardView imageCardView = new ImageCardView(context, null, 0, 6, null);
            imageCardView.bind((ImageCardDisplayModel) obj);
            if (i2 != CollectionsKt.getLastIndex(list2)) {
                FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(0, 0, this.marginEnd, 0);
                imageCardView.setLayoutParams(layoutParams);
            }
            flexboxLayout.addView(imageCardView);
            arrayList.add(Unit.INSTANCE);
            i2 = i3;
        }
        if (z) {
            FlexboxLayout flexboxLayout2 = this.binding.container;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            TextCardView textCardView = new TextCardView(context2, null, 0, 6, null);
            textCardView.bind(new TextCardDisplayModel(null, null, "+" + getTextCardNumber(list), 0, 0, 0, 59, null));
            flexboxLayout2.addView(textCardView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(ImageCardListDisplayModel imageCardListDisplayModel) {
        Intrinsics.checkNotNullParameter(imageCardListDisplayModel, "imageCardListDisplayModel");
        setContentDescription(imageCardListDisplayModel.getContentDescriptionValue());
        getMargin(imageCardListDisplayModel.getMaxImageSize());
        this.maxImageSize = imageCardListDisplayModel.getMaxImageSize();
        setItemList(imageCardListDisplayModel.getItemList());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageCardListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ImageCardListView(Context context, AttributeSet attributeSet, int i) {
        Object obj;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewImageCardListBinding viewImageCardListBindingInflate = ViewImageCardListBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewImageCardListBindingInflate, "inflate(...)");
        this.binding = viewImageCardListBindingInflate;
        FlexboxLayout flexboxLayout = viewImageCardListBindingInflate.container;
        flexboxLayout.setJustifyContent(0);
        flexboxLayout.setFlexWrap(1);
        flexboxLayout.setAlignItems(4);
        flexboxLayout.setAlignContent(5);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.ImageCardListView, 0, 0);
        try {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(R.styleable.ImageCardListView_maxImage, -1)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                obj = 3;
            }
            this.maxImageSize = ((Number) obj).intValue();
            getMargin(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ImageCardListView_marginSize, -1));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ ImageCardListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
