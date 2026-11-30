package com.disney.wdpro.tangram_ui.mycenter.aboutRules;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram_ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/aboutRules/AboutRulesPhoneCell;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/mycenter/aboutRules/AboutRulesPhoneView;", "<init>", "()V", "titleTextView", "Landroid/widget/TextView;", "subTitleTextView", "bottomItemRootView", "Landroid/widget/RelativeLayout;", "dividerLine", "Landroid/view/View;", "initView", "", "view", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AboutRulesPhoneCell extends StructuralCell<AboutRulesPhoneView> {
    private RelativeLayout bottomItemRootView;
    private View dividerLine;
    private TextView subTitleTextView;
    private TextView titleTextView;

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(AboutRulesPhoneView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnClickListener(this);
        this.titleTextView = view.getTitleTextView();
        this.subTitleTextView = view.getSubTitleTextView();
        this.bottomItemRootView = (RelativeLayout) view.findViewById(R.id.aboutItemRootView);
        this.dividerLine = view.findViewById(R.id.aboutDividerLine);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(AboutRulesPhoneView view, BaseData baseData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        TextView textView = this.titleTextView;
        RelativeLayout relativeLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            textView = null;
        }
        StructuralCellHelperKt.setTitleStyle(this, textView, baseData);
        TextView textView2 = this.subTitleTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitleTextView");
            textView2 = null;
        }
        StructuralCellHelperKt.setSubTitleStyle(this, textView2, baseData);
        boolean z = StructuralCellHelperKt.getRealItemSize(this) == getPosotion() + 1;
        View view2 = this.dividerLine;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dividerLine");
            view2 = null;
        }
        view2.setVisibility(z ? 4 : 0);
        if (getPosotion() == 0) {
            RelativeLayout relativeLayout2 = this.bottomItemRootView;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomItemRootView");
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setBackgroundResource(R.drawable.mycenter_list_header_bg);
            return;
        }
        if (z) {
            RelativeLayout relativeLayout3 = this.bottomItemRootView;
            if (relativeLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomItemRootView");
            } else {
                relativeLayout = relativeLayout3;
            }
            relativeLayout.setBackgroundResource(R.drawable.mycenter_bottom_item_last_bg);
            return;
        }
        RelativeLayout relativeLayout4 = this.bottomItemRootView;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomItemRootView");
        } else {
            relativeLayout = relativeLayout4;
        }
        relativeLayout.setBackgroundResource(R.drawable.mycenter_bottom_item_bg);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(AboutRulesPhoneView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }
}
