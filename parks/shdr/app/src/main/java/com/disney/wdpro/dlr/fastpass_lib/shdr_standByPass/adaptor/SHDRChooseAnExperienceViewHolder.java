package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestInfo;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.view.SHDRCAECollapsedCardLayout;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000f2\u00020\u0001:\u0006\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&\u0082\u0001\u0005\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "EditGroupAndChangeCategory", "SHDRNormalCard", "SHDRNotAvailable", "SHDRGoDpa", "SHDRLoading", "Companion", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$EditGroupAndChangeCategory;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$SHDRGoDpa;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$SHDRLoading;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$SHDRNormalCard;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$SHDRNotAvailable;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDRChooseAnExperienceViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder;", "viewType", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/ChooseAnExperienceViewTypeWrapper;", "parent", "Landroid/view/ViewGroup;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ChooseAnExperienceViewTypeWrapper.values().length];
                try {
                    iArr[ChooseAnExperienceViewTypeWrapper.EditGroupAndChangeCategory.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChooseAnExperienceViewTypeWrapper.NormalCard.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ChooseAnExperienceViewTypeWrapper.NotAvailableCard.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ChooseAnExperienceViewTypeWrapper.GoToDpa.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ChooseAnExperienceViewTypeWrapper.Loading.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SHDRChooseAnExperienceViewHolder from(ChooseAnExperienceViewTypeWrapper viewType, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            int i = WhenMappings.$EnumSwitchMapping$0[viewType.ordinal()];
            if (i == 1) {
                View viewInflate = layoutInflaterFrom.inflate(R.layout.shdr_cae_edit_group_and_change_category_item, parent, false);
                Intrinsics.checkNotNull(viewInflate);
                return new EditGroupAndChangeCategory(viewInflate);
            }
            if (i == 2) {
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.shdr_cae_normal_card_item, parent, false);
                Intrinsics.checkNotNull(viewInflate2);
                return new SHDRNormalCard(viewInflate2);
            }
            if (i == 3) {
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.shdr_cae_not_available_card_item, parent, false);
                Intrinsics.checkNotNull(viewInflate3);
                return new SHDRNotAvailable(viewInflate3);
            }
            if (i == 4) {
                View viewInflate4 = layoutInflaterFrom.inflate(R.layout.shdr_cae_go_dpa_item, parent, false);
                Intrinsics.checkNotNull(viewInflate4);
                return new SHDRGoDpa(viewInflate4);
            }
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            View viewInflate5 = layoutInflaterFrom.inflate(com.disney.wdpro.support.R.layout.mulan_loading_view, parent, false);
            Intrinsics.checkNotNull(viewInflate5);
            return new SHDRLoading(viewInflate5);
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001a\u001a\u00020\u001b*\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$EditGroupAndChangeCategory;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "collapsedCardLayout", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/view/SHDRCAECollapsedCardLayout;", "createPartyOf", "Lcom/google/android/material/textview/MaterialTextView;", "editGroup", "changeCategory", "editGroupText", "changeCategoryText", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "bindCollapsedCard", "guests", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "bindSizeOfCreateParty", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "guestsNumberText", "dp", "", "getDp", "(I)I", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class EditGroupAndChangeCategory extends SHDRChooseAnExperienceViewHolder {
        private final View changeCategory;
        private final MaterialTextView changeCategoryText;
        private final SHDRCAECollapsedCardLayout collapsedCardLayout;
        private final MaterialTextView createPartyOf;
        private final View editGroup;
        private final MaterialTextView editGroupText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditGroupAndChangeCategory(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = this.itemView.findViewById(R.id.collapsedCardLayout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.collapsedCardLayout = (SHDRCAECollapsedCardLayout) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.createPartyOf);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.createPartyOf = (MaterialTextView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R.id.editGroup);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.editGroup = viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R.id.changeCategory);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.changeCategory = viewFindViewById4;
            View viewFindViewById5 = this.itemView.findViewById(R.id.editGroupText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.editGroupText = (MaterialTextView) viewFindViewById5;
            View viewFindViewById6 = this.itemView.findViewById(R.id.changeCategoryText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.changeCategoryText = (MaterialTextView) viewFindViewById6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$1(SHDRChooseAnExperienceItem sHDRChooseAnExperienceItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRChooseAnExperienceItem.EditGroupAndChangeCategory) sHDRChooseAnExperienceItem).getOnClickEditGroup().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$2(SHDRChooseAnExperienceItem sHDRChooseAnExperienceItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRChooseAnExperienceItem.EditGroupAndChangeCategory) sHDRChooseAnExperienceItem).getOnClickChangeCategory().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        private final void bindCollapsedCard(List<SHDRGuestInfo> guests) {
            this.collapsedCardLayout.setGap(getDp(6));
            for (SHDRGuestInfo sHDRGuestInfo : CollectionsKt.reversed(guests)) {
                View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.shdr_review_and_confirm_collapsed_card, (ViewGroup) null, false);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.cardImage);
                if (sHDRGuestInfo.isTicket()) {
                    Glide.with(this.itemView.getContext()).load(Integer.valueOf(R.drawable.dsp_ticket_card)).into(imageView);
                } else {
                    RequestOptions requestOptionsPlaceholder = new RequestOptions().placeholder(R.drawable.ap_default);
                    Intrinsics.checkNotNullExpressionValue(requestOptionsPlaceholder, "placeholder(...)");
                    Glide.with(this.itemView.getContext()).load(sHDRGuestInfo.getImgUrl()).apply((BaseRequestOptions<?>) requestOptionsPlaceholder).into(imageView);
                }
                this.collapsedCardLayout.addView(viewInflate);
            }
        }

        private final void bindSizeOfCreateParty(String size, String guestsNumberText) {
            String strReplace$default = StringsKt.replace$default(guestsNumberText, "[count]", size, false, 4, (Object) null);
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strReplace$default, size, 0, false, 6, (Object) null);
            int length = size.length() + iIndexOf$default;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strReplace$default);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.itemView.getContext().getColor(R.color.create_party_view_photo)), iIndexOf$default, length, 18);
            this.createPartyOf.setText(spannableStringBuilder);
        }

        private final int getDp(int i) {
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return finderUtils.dipToPx(context, i);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder
        public void bind(final SHDRChooseAnExperienceItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRChooseAnExperienceItem.EditGroupAndChangeCategory)) {
                throw new IllegalArgumentException(" binding wrong type");
            }
            SHDRChooseAnExperienceItem.EditGroupAndChangeCategory editGroupAndChangeCategory = (SHDRChooseAnExperienceItem.EditGroupAndChangeCategory) item;
            bindCollapsedCard(editGroupAndChangeCategory.getGuests());
            bindSizeOfCreateParty(String.valueOf(editGroupAndChangeCategory.getGuests().size()), editGroupAndChangeCategory.getGuestsNumberText());
            this.editGroupText.setText(editGroupAndChangeCategory.getEditGroupText());
            this.changeCategoryText.setText(editGroupAndChangeCategory.getChangeCategoryText());
            this.editGroup.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder$EditGroupAndChangeCategory$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRChooseAnExperienceViewHolder.EditGroupAndChangeCategory.bind$lambda$1(item, view);
                }
            });
            this.changeCategory.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder$EditGroupAndChangeCategory$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRChooseAnExperienceViewHolder.EditGroupAndChangeCategory.bind$lambda$2(item, view);
                }
            });
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$SHDRGoDpa;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "titleText", "Lcom/google/android/material/textview/MaterialTextView;", "contentText", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SHDRGoDpa extends SHDRChooseAnExperienceViewHolder {
        private final MaterialTextView contentText;
        private final MaterialTextView titleText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHDRGoDpa(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = this.itemView.findViewById(R.id.titleText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.titleText = (MaterialTextView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.contentText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.contentText = (MaterialTextView) viewFindViewById2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$1(SHDRChooseAnExperienceItem sHDRChooseAnExperienceItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRChooseAnExperienceItem.GoToDpa) sHDRChooseAnExperienceItem).getOnClickGoDpa().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder
        public void bind(final SHDRChooseAnExperienceItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRChooseAnExperienceItem.GoToDpa)) {
                throw new IllegalArgumentException(" binding wrong type");
            }
            SHDRChooseAnExperienceItem.GoToDpa goToDpa = (SHDRChooseAnExperienceItem.GoToDpa) item;
            this.titleText.setText(goToDpa.getTitleText());
            this.contentText.setText(goToDpa.getContentText());
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder$SHDRGoDpa$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRChooseAnExperienceViewHolder.SHDRGoDpa.bind$lambda$1(item, view);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$SHDRLoading;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SHDRLoading extends SHDRChooseAnExperienceViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHDRLoading(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder
        public void bind(SHDRChooseAnExperienceItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRChooseAnExperienceItem.Loading)) {
                throw new IllegalArgumentException(" binding wrong type");
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$SHDRNormalCard;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "image", "Lcom/google/android/material/imageview/ShapeableImageView;", "name", "Lcom/google/android/material/textview/MaterialTextView;", "tag", "timeWindow", "lockOffer", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SHDRNormalCard extends SHDRChooseAnExperienceViewHolder {
        private final ShapeableImageView image;
        private final View lockOffer;
        private final MaterialTextView name;
        private final MaterialTextView tag;
        private final MaterialTextView timeWindow;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHDRNormalCard(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = this.itemView.findViewById(R.id.image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.image = (ShapeableImageView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.name = (MaterialTextView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R.id.tag);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tag = (MaterialTextView) viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R.id.timeWindow);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.timeWindow = (MaterialTextView) viewFindViewById4;
            View viewFindViewById5 = this.itemView.findViewById(R.id.lockOffer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.lockOffer = viewFindViewById5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$2(SHDRChooseAnExperienceItem sHDRChooseAnExperienceItem) {
            ((SHDRChooseAnExperienceItem.NormalCard) sHDRChooseAnExperienceItem).getOnClickLockOffer().mo3339invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$3(SHDRChooseAnExperienceItem sHDRChooseAnExperienceItem) {
            ((SHDRChooseAnExperienceItem.NormalCard) sHDRChooseAnExperienceItem).getOnClickItem().mo3339invoke();
            return Unit.INSTANCE;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder
        public void bind(final SHDRChooseAnExperienceItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRChooseAnExperienceItem.NormalCard)) {
                throw new IllegalArgumentException(" binding wrong type");
            }
            RequestOptions requestOptionsPlaceholder = new RequestOptions().placeholder(R.drawable.ap_default);
            Intrinsics.checkNotNullExpressionValue(requestOptionsPlaceholder, "placeholder(...)");
            SHDRChooseAnExperienceItem.NormalCard normalCard = (SHDRChooseAnExperienceItem.NormalCard) item;
            Glide.with(this.itemView.getContext()).load(normalCard.getImageUrl()).apply((BaseRequestOptions<?>) requestOptionsPlaceholder).into(this.image);
            this.name.setText(normalCard.getName());
            String height = normalCard.getHeight();
            if (height != null) {
                this.tag.setText(height);
                this.tag.setVisibility(0);
            }
            this.timeWindow.setText(normalCard.getTimeWindow());
            ViewExtensionKt.setDebouncedOnClickListener$default(this.lockOffer, 0L, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder$SHDRNormalCard$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return SHDRChooseAnExperienceViewHolder.SHDRNormalCard.bind$lambda$2(item);
                }
            }, 1, null);
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtensionKt.setDebouncedOnClickListener$default(itemView, 0L, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder$SHDRNormalCard$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return SHDRChooseAnExperienceViewHolder.SHDRNormalCard.bind$lambda$3(item);
                }
            }, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder$SHDRNotAvailable;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "image", "Lcom/google/android/material/imageview/ShapeableImageView;", "name", "Lcom/google/android/material/textview/MaterialTextView;", "tag", "notAvailableNoticeText", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SHDRNotAvailable extends SHDRChooseAnExperienceViewHolder {
        private final ShapeableImageView image;
        private final MaterialTextView name;
        private final MaterialTextView notAvailableNoticeText;
        private final MaterialTextView tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHDRNotAvailable(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = this.itemView.findViewById(R.id.image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.image = (ShapeableImageView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.name = (MaterialTextView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R.id.tag);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tag = (MaterialTextView) viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R.id.notAvailableNoticeText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.notAvailableNoticeText = (MaterialTextView) viewFindViewById4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$2(SHDRChooseAnExperienceItem sHDRChooseAnExperienceItem) {
            ((SHDRChooseAnExperienceItem.NotAvailableCard) sHDRChooseAnExperienceItem).getOnClickItem().mo3339invoke();
            return Unit.INSTANCE;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder
        public void bind(final SHDRChooseAnExperienceItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRChooseAnExperienceItem.NotAvailableCard)) {
                throw new IllegalArgumentException(" binding wrong type");
            }
            RequestOptions requestOptionsPlaceholder = new RequestOptions().placeholder(R.drawable.ap_default);
            Intrinsics.checkNotNullExpressionValue(requestOptionsPlaceholder, "placeholder(...)");
            SHDRChooseAnExperienceItem.NotAvailableCard notAvailableCard = (SHDRChooseAnExperienceItem.NotAvailableCard) item;
            Glide.with(this.itemView.getContext()).load(notAvailableCard.getImageUrl()).apply((BaseRequestOptions<?>) requestOptionsPlaceholder).into(this.image);
            this.name.setText(notAvailableCard.getName());
            String height = notAvailableCard.getHeight();
            if (height != null) {
                this.tag.setText(height);
                this.tag.setVisibility(0);
            }
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtensionKt.setDebouncedOnClickListener$default(itemView, 0L, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceViewHolder$SHDRNotAvailable$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return SHDRChooseAnExperienceViewHolder.SHDRNotAvailable.bind$lambda$2(item);
                }
            }, 1, null);
            this.notAvailableNoticeText.setText(notAvailableCard.getNotAvailableNoticeText());
        }
    }

    private SHDRChooseAnExperienceViewHolder(View view) {
        super(view);
    }

    public /* synthetic */ SHDRChooseAnExperienceViewHolder(View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(view);
    }

    public abstract void bind(SHDRChooseAnExperienceItem item);
}
