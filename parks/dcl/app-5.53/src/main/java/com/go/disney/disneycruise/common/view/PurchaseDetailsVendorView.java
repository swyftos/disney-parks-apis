package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.PurchaseDetailsVendorModel;
import com.go.disney.disneycruise.common.model.PurchaseDetailsVendorState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PurchaseDetailsVendorView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0016\u0010\u001c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R.\u0010 \u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R.\u0010)\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R.\u0010,\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R.\u0010/\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010!\u001a\u0004\b0\u0010#\"\u0004\b1\u0010%R.\u00102\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010!\u001a\u0004\b3\u0010#\"\u0004\b4\u0010%R.\u00105\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010!\u001a\u0004\b6\u0010#\"\u0004\b7\u0010%R.\u00108\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010!\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R.\u0010;\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010!\u001a\u0004\b<\u0010#\"\u0004\b=\u0010%R.\u0010>\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010!\u001a\u0004\b?\u0010#\"\u0004\b@\u0010%R.\u0010B\u001a\u0004\u0018\u00010A2\b\u0010\u001f\u001a\u0004\u0018\u00010A8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR.\u0010H\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010!\u001a\u0004\bI\u0010#\"\u0004\bJ\u0010%R.\u0010K\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010!\u001a\u0004\bL\u0010#\"\u0004\bM\u0010%¨\u0006N"}, d2 = {"Lcom/go/disney/disneycruise/common/view/PurchaseDetailsVendorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/go/disney/disneycruise/common/model/PurchaseDetailsVendorState;", "purchaseDetailsVendorState", "", "render", "(Lcom/go/disney/disneycruise/common/model/PurchaseDetailsVendorState;)V", "", "defStyle", "readAttributes", "(Landroid/util/AttributeSet;I)V", "venue_total_constraint_layout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "purchase_crew_constraint_layout", "Landroid/widget/TextView;", "crew_member_id_tv", "Landroid/widget/TextView;", "crew_member_name_tv", "purchase_time_tv", "purchase_date_tv", "total_price_tv", "check_number_tv", "product_id_tv", "venue_name_tv", "", "value", "venueName", "Ljava/lang/String;", "getVenueName", "()Ljava/lang/String;", "setVenueName", "(Ljava/lang/String;)V", "productId", "getProductId", "setProductId", "totalPrice", "getTotalPrice", "setTotalPrice", "totalPriceContentDescription", "getTotalPriceContentDescription", "setTotalPriceContentDescription", "purchaseTime", "getPurchaseTime", "setPurchaseTime", "purchaseDate", "getPurchaseDate", "setPurchaseDate", "checkNumber", "getCheckNumber", "setCheckNumber", "crewMemberName", "getCrewMemberName", "setCrewMemberName", "crewMemberId", "getCrewMemberId", "setCrewMemberId", "guestInfoContentDescription", "getGuestInfoContentDescription", "setGuestInfoContentDescription", "", "splitViewForAccessibility", "Ljava/lang/Boolean;", "getSplitViewForAccessibility", "()Ljava/lang/Boolean;", "setSplitViewForAccessibility", "(Ljava/lang/Boolean;)V", "castMemberNameContentDescription", "getCastMemberNameContentDescription", "setCastMemberNameContentDescription", "castMemberIdContentDescription", "getCastMemberIdContentDescription", "setCastMemberIdContentDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPurchaseDetailsVendorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PurchaseDetailsVendorView.kt\ncom/go/disney/disneycruise/common/view/PurchaseDetailsVendorView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n1#2:277\n*E\n"})
public final class PurchaseDetailsVendorView extends ConstraintLayout {
    private String castMemberIdContentDescription;
    private String castMemberNameContentDescription;
    private String checkNumber;
    private TextView check_number_tv;
    private String crewMemberId;
    private String crewMemberName;
    private TextView crew_member_id_tv;
    private TextView crew_member_name_tv;
    private String guestInfoContentDescription;
    private String productId;
    private TextView product_id_tv;
    private String purchaseDate;
    private String purchaseTime;
    private ConstraintLayout purchase_crew_constraint_layout;
    private TextView purchase_date_tv;
    private TextView purchase_time_tv;
    private Boolean splitViewForAccessibility;
    private String totalPrice;
    private String totalPriceContentDescription;
    private TextView total_price_tv;
    private String venueName;
    private TextView venue_name_tv;
    private ConstraintLayout venue_total_constraint_layout;

    public final String getVenueName() {
        return this.venueName;
    }

    public final void setVenueName(String str) {
        int i;
        this.venueName = str;
        TextView textView = this.venue_name_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getProductId() {
        return this.productId;
    }

    public final void setProductId(String str) {
        int i;
        this.productId = str;
        TextView textView = this.product_id_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public final void setTotalPrice(String str) {
        int i;
        this.totalPrice = str;
        TextView textView = this.total_price_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getTotalPriceContentDescription() {
        return this.totalPriceContentDescription;
    }

    public final void setTotalPriceContentDescription(String str) {
        TextView textView;
        this.totalPriceContentDescription = str;
        if (str == null || (textView = this.total_price_tv) == null) {
            return;
        }
        textView.setContentDescription(str);
    }

    public final String getPurchaseTime() {
        return this.purchaseTime;
    }

    public final void setPurchaseTime(String str) {
        int i;
        this.purchaseTime = str;
        TextView textView = this.purchase_time_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getPurchaseDate() {
        return this.purchaseDate;
    }

    public final void setPurchaseDate(String str) {
        int i;
        this.purchaseDate = str;
        TextView textView = this.purchase_date_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getCheckNumber() {
        return this.checkNumber;
    }

    public final void setCheckNumber(String str) {
        int i;
        this.checkNumber = str;
        TextView textView = this.check_number_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getCrewMemberName() {
        return this.crewMemberName;
    }

    public final void setCrewMemberName(String str) {
        int i;
        this.crewMemberName = str;
        TextView textView = this.crew_member_name_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getCrewMemberId() {
        return this.crewMemberId;
    }

    public final void setCrewMemberId(String str) {
        int i;
        this.crewMemberId = str;
        TextView textView = this.crew_member_id_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getGuestInfoContentDescription() {
        return this.guestInfoContentDescription;
    }

    public final void setGuestInfoContentDescription(String str) {
        TextView textView;
        this.guestInfoContentDescription = str;
        TextView textView2 = this.purchase_time_tv;
        if (((textView2 == null || textView2.getVisibility() != 0) && ((textView = this.purchase_date_tv) == null || textView.getVisibility() != 0)) || str == null) {
            return;
        }
        this.purchase_crew_constraint_layout.setContentDescription(str);
    }

    public final Boolean getSplitViewForAccessibility() {
        return this.splitViewForAccessibility;
    }

    public final void setSplitViewForAccessibility(Boolean bool) {
        this.splitViewForAccessibility = bool;
        if (bool != null) {
            if (bool.booleanValue()) {
                this.venue_total_constraint_layout.setImportantForAccessibility(2);
                this.purchase_crew_constraint_layout.setImportantForAccessibility(2);
            } else {
                this.venue_total_constraint_layout.setImportantForAccessibility(1);
                this.purchase_crew_constraint_layout.setImportantForAccessibility(1);
            }
        }
    }

    public final String getCastMemberNameContentDescription() {
        return this.castMemberNameContentDescription;
    }

    public final void setCastMemberNameContentDescription(String str) {
        this.castMemberNameContentDescription = str;
        TextView textView = this.crew_member_name_tv;
        if (textView == null || textView.getVisibility() != 0 || str == null) {
            return;
        }
        this.crew_member_name_tv.setContentDescription(str);
    }

    public final String getCastMemberIdContentDescription() {
        return this.castMemberIdContentDescription;
    }

    public final void setCastMemberIdContentDescription(String str) {
        this.castMemberIdContentDescription = str;
        TextView textView = this.crew_member_id_tv;
        if (textView == null || textView.getVisibility() != 0 || str == null) {
            return;
        }
        this.crew_member_id_tv.setContentDescription(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PurchaseDetailsVendorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_purchase_details_vendor, (ViewGroup) this, true);
        this.venue_total_constraint_layout = findViewById(R$id.venue_total_constraint_layout);
        this.purchase_crew_constraint_layout = findViewById(R$id.purchase_crew_constraint_layout);
        this.crew_member_id_tv = (TextView) findViewById(R$id.crew_member_id_tv);
        this.crew_member_name_tv = (TextView) findViewById(R$id.crew_member_name_tv);
        this.purchase_time_tv = (TextView) findViewById(R$id.purchase_time_tv);
        this.purchase_date_tv = (TextView) findViewById(R$id.purchase_date_tv);
        this.total_price_tv = (TextView) findViewById(R$id.total_price_tv);
        this.check_number_tv = (TextView) findViewById(R$id.check_number_tv);
        this.product_id_tv = (TextView) findViewById(R$id.product_id_tv);
        this.venue_name_tv = (TextView) findViewById(R$id.venue_name_tv);
        readAttributes(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(PurchaseDetailsVendorState purchaseDetailsVendorState) {
        Intrinsics.checkNotNullParameter(purchaseDetailsVendorState, "purchaseDetailsVendorState");
        if (purchaseDetailsVendorState instanceof PurchaseDetailsVendorModel) {
            PurchaseDetailsVendorModel purchaseDetailsVendorModel = (PurchaseDetailsVendorModel) purchaseDetailsVendorState;
            setVenueName(purchaseDetailsVendorModel.getVenueName());
            setTotalPrice(purchaseDetailsVendorModel.getTotalPrice());
            setProductId(purchaseDetailsVendorModel.getProductId());
            setPurchaseTime(purchaseDetailsVendorModel.getPurchaseTime());
            setPurchaseDate(purchaseDetailsVendorModel.getPurchaseDate());
            setCheckNumber(purchaseDetailsVendorModel.getCheckNumber());
            setCrewMemberName(purchaseDetailsVendorModel.getCrewMemberName());
            setCrewMemberId(purchaseDetailsVendorModel.getCrewMemberId());
            setSplitViewForAccessibility(purchaseDetailsVendorModel.getSplitViewForAccessibility());
            setGuestInfoContentDescription(purchaseDetailsVendorModel.getGuestInfoContentDescription());
            setCastMemberNameContentDescription(purchaseDetailsVendorModel.getCastMemberNameContentDescription());
            setCastMemberIdContentDescription(purchaseDetailsVendorModel.getCastMemberIdContentDescription());
            setTotalPriceContentDescription(purchaseDetailsVendorModel.getTotalPriceContentDescription());
            Integer marginTop = purchaseDetailsVendorModel.getMarginTop();
            if (marginTop != null) {
                int iIntValue = marginTop.intValue();
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getContext().getResources().getDimensionPixelSize(iIntValue);
            }
            Integer marginBottom = purchaseDetailsVendorModel.getMarginBottom();
            if (marginBottom != null) {
                int iIntValue2 = marginBottom.intValue();
                ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getContext().getResources().getDimensionPixelSize(iIntValue2);
            }
            ConstraintLayout constraintLayout = this.venue_total_constraint_layout;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(purchaseDetailsVendorModel.getHideVenueTotalLayout() ? 8 : 0);
            }
            ConstraintLayout constraintLayout2 = this.purchase_crew_constraint_layout;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(purchaseDetailsVendorModel.getHidePurchaseCrewLayout() ? 8 : 0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.PurchaseDetailsVendorView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.PurchaseDetailsVendorView_venueName);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.PurchaseDetailsVendorView_totalPrice);
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.PurchaseDetailsVendorView_purchaseTime);
        String string4 = typedArrayObtainStyledAttributes.getString(R$styleable.PurchaseDetailsVendorView_purchaseDate);
        String string5 = typedArrayObtainStyledAttributes.getString(R$styleable.PurchaseDetailsVendorView_checkNumber);
        String string6 = typedArrayObtainStyledAttributes.getString(R$styleable.PurchaseDetailsVendorView_crewMemberName);
        String string7 = typedArrayObtainStyledAttributes.getString(R$styleable.PurchaseDetailsVendorView_crewMemberId);
        String string8 = typedArrayObtainStyledAttributes.getString(R$styleable.PurchaseDetailsVendorView_productId);
        typedArrayObtainStyledAttributes.recycle();
        render(new PurchaseDetailsVendorModel(string, string2, string8, string3, string4, string5, string6, string7, null, null, null, null, null, null, null, false, false, 130816, null));
    }
}
