package com.disney.wdpro.mmdp.manage.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$DigitalPassHolder;", "Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$DigitalPassHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$DigitalPassHolder;Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;)V", "Companion", "Model", "DigitalPassHolder", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class GuestDigitalPassDelegateAdapter implements com.disney.wdpro.commons.adapter.c<DigitalPassHolder, Model> {
    public static final int VIEW_TYPE = 501;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\n \u000f*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\n \u000f*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\n \u000f*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u001c\u0010\u001a\u001a\n \u000f*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$DigitalPassHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;)V", "", "defaultBottomBarBackground", "I", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "guestActionsContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/ImageView;", "passImage", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "passGuestName", "Landroid/widget/TextView;", "changeThemeBtn", "Landroid/widget/FrameLayout;", "changeThemeContainer", "Landroid/widget/FrameLayout;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGuestDigitalPassDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestDigitalPassDelegateAdapter.kt\ncom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$DigitalPassHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
    public static final class DigitalPassHolder extends RecyclerView.g0 {
        private final TextView changeThemeBtn;
        private final FrameLayout changeThemeContainer;
        private final int defaultBottomBarBackground;
        private final ConstraintLayout guestActionsContainer;
        private final TextView passGuestName;
        private final ImageView passImage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DigitalPassHolder(@NotNull ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_manage_page_guest_pass, false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.defaultBottomBarBackground = androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.mmdp_card_placeholder_color);
            this.guestActionsContainer = ((RecyclerView.g0) this).itemView.findViewById(R.id.guestActionsContainer);
            this.passImage = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.passImage);
            this.passGuestName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.passGuestName);
            this.changeThemeBtn = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.changeThemeBtn);
            this.changeThemeContainer = (FrameLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.changeThemeContainer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$2$0(Model model) {
            model.getChangeDesignListener().invoke(model);
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            View view = ((RecyclerView.g0) this).itemView;
            this.guestActionsContainer.setBackgroundColor(this.defaultBottomBarBackground);
            MmdpPassTheme themeInformation = model.getThemeInformation();
            if (themeInformation == null || themeInformation.getThemeAsset().getImageHolder().getUrlPath() == null) {
                themeInformation = null;
            }
            if (themeInformation != null) {
                String urlPath = themeInformation.getThemeAsset().getImageHolder().getUrlPath();
                if (urlPath != null) {
                    Picasso.get().load(urlPath).placeholder(model.getPlaceholderDrawable()).into(this.passImage, new Callback() { // from class: com.disney.wdpro.mmdp.manage.adapter.GuestDigitalPassDelegateAdapter$DigitalPassHolder$bind$1$1$1
                        public void onError(Exception e) {
                        }

                        public void onSuccess() {
                            this.this$0.guestActionsContainer.setBackgroundColor(model.getThemeInformation().getThemeAsset().getColor());
                        }
                    });
                }
            } else {
                Picasso.get().load(model.getPlaceholderDrawable()).into(this.passImage);
            }
            view.setContentDescription(model.getPassContentDescription().toString());
            this.passGuestName.setText(model.getGuest().getName());
            this.changeThemeBtn.setText(model.getChangeDesignButton().getText());
            FrameLayout frameLayout = this.changeThemeContainer;
            frameLayout.setContentDescription(frameLayout.getContext().getString(R.string.content_description_with_button_role, model.getChangeDesignButton().getAccessibilityText()));
            Intrinsics.checkNotNull(frameLayout);
            ViewExtensionsKt.setOnDebouncedClickListener$default(frameLayout, 0, new Function0() { // from class: com.disney.wdpro.mmdp.manage.adapter.a
                public final Object invoke() {
                    return GuestDigitalPassDelegateAdapter.DigitalPassHolder.bind$lambda$0$2$0(model);
                }
            }, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001:\u00012BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010!\u001a\u00020\tH\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0001H\u0016J\u0010\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0001H\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u0015\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003J]\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010.\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\tHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "passId", "", "guest", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "themeInformation", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "placeholderDrawable", "", "changeDesignListener", "Lkotlin/Function1;", "", "passContentDescription", "Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model$PassContentDescription;", "changeDesignButton", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;ILkotlin/jvm/functions/Function1;Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model$PassContentDescription;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "getPassId", "()Ljava/lang/String;", "getGuest", "()Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "getThemeInformation", "()Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "getPlaceholderDrawable", "()I", "getChangeDesignListener", "()Lkotlin/jvm/functions/Function1;", "getPassContentDescription", "()Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model$PassContentDescription;", "getChangeDesignButton", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getViewType", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "hashCode", "toString", "PassContentDescription", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final MmdpAccessibilityText changeDesignButton;

        @NotNull
        private final Function1<Model, Unit> changeDesignListener;

        @NotNull
        private final MmdpGuest guest;

        @NotNull
        private final PassContentDescription passContentDescription;

        @NotNull
        private final String passId;
        private final int placeholderDrawable;

        @Nullable
        private final MmdpPassTheme themeInformation;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0006H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model$PassContentDescription;", "", "currentIndex", "", "totalPasses", "guestName", "", "themeName", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "getCurrentIndex", "()I", "getTotalPasses", "getGuestName", "()Ljava/lang/String;", "getThemeName", "toString", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PassContentDescription {
            private final int currentIndex;

            @NotNull
            private final String guestName;

            @NotNull
            private final String themeName;
            private final int totalPasses;

            public PassContentDescription(int i, int i2, @NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "guestName");
                Intrinsics.checkNotNullParameter(str2, "themeName");
                this.currentIndex = i;
                this.totalPasses = i2;
                this.guestName = str;
                this.themeName = str2;
            }

            public static /* synthetic */ PassContentDescription copy$default(PassContentDescription passContentDescription, int i, int i2, String str, String str2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = passContentDescription.currentIndex;
                }
                if ((i3 & 2) != 0) {
                    i2 = passContentDescription.totalPasses;
                }
                if ((i3 & 4) != 0) {
                    str = passContentDescription.guestName;
                }
                if ((i3 & 8) != 0) {
                    str2 = passContentDescription.themeName;
                }
                return passContentDescription.copy(i, i2, str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCurrentIndex() {
                return this.currentIndex;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getTotalPasses() {
                return this.totalPasses;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getGuestName() {
                return this.guestName;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getThemeName() {
                return this.themeName;
            }

            @NotNull
            public final PassContentDescription copy(int currentIndex, int totalPasses, @NotNull String guestName, @NotNull String themeName) {
                Intrinsics.checkNotNullParameter(guestName, "guestName");
                Intrinsics.checkNotNullParameter(themeName, "themeName");
                return new PassContentDescription(currentIndex, totalPasses, guestName, themeName);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PassContentDescription)) {
                    return false;
                }
                PassContentDescription passContentDescription = (PassContentDescription) other;
                return this.currentIndex == passContentDescription.currentIndex && this.totalPasses == passContentDescription.totalPasses && Intrinsics.areEqual(this.guestName, passContentDescription.guestName) && Intrinsics.areEqual(this.themeName, passContentDescription.themeName);
            }

            public final int getCurrentIndex() {
                return this.currentIndex;
            }

            @NotNull
            public final String getGuestName() {
                return this.guestName;
            }

            @NotNull
            public final String getThemeName() {
                return this.themeName;
            }

            public final int getTotalPasses() {
                return this.totalPasses;
            }

            public int hashCode() {
                return (((((Integer.hashCode(this.currentIndex) * 31) + Integer.hashCode(this.totalPasses)) * 31) + this.guestName.hashCode()) * 31) + this.themeName.hashCode();
            }

            @NotNull
            public String toString() {
                return "Digital Passes " + this.currentIndex + " of " + this.totalPasses + ", " + this.guestName + ", " + this.themeName;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Model(@NotNull String str, @NotNull MmdpGuest mmdpGuest, @Nullable MmdpPassTheme mmdpPassTheme, int i, @NotNull Function1<? super Model, Unit> function1, @NotNull PassContentDescription passContentDescription, @NotNull MmdpAccessibilityText mmdpAccessibilityText) {
            Intrinsics.checkNotNullParameter(str, "passId");
            Intrinsics.checkNotNullParameter(mmdpGuest, "guest");
            Intrinsics.checkNotNullParameter(function1, "changeDesignListener");
            Intrinsics.checkNotNullParameter(passContentDescription, "passContentDescription");
            Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "changeDesignButton");
            this.passId = str;
            this.guest = mmdpGuest;
            this.themeInformation = mmdpPassTheme;
            this.placeholderDrawable = i;
            this.changeDesignListener = function1;
            this.passContentDescription = passContentDescription;
            this.changeDesignButton = mmdpAccessibilityText;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, String str, MmdpGuest mmdpGuest, MmdpPassTheme mmdpPassTheme, int i, Function1 function1, PassContentDescription passContentDescription, MmdpAccessibilityText mmdpAccessibilityText, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = model.passId;
            }
            if ((i2 & 2) != 0) {
                mmdpGuest = model.guest;
            }
            if ((i2 & 4) != 0) {
                mmdpPassTheme = model.themeInformation;
            }
            if ((i2 & 8) != 0) {
                i = model.placeholderDrawable;
            }
            if ((i2 & 16) != 0) {
                function1 = model.changeDesignListener;
            }
            if ((i2 & 32) != 0) {
                passContentDescription = model.passContentDescription;
            }
            if ((i2 & 64) != 0) {
                mmdpAccessibilityText = model.changeDesignButton;
            }
            PassContentDescription passContentDescription2 = passContentDescription;
            MmdpAccessibilityText mmdpAccessibilityText2 = mmdpAccessibilityText;
            Function1 function2 = function1;
            MmdpPassTheme mmdpPassTheme2 = mmdpPassTheme;
            return model.copy(str, mmdpGuest, mmdpPassTheme2, i, function2, passContentDescription2, mmdpAccessibilityText2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPassId() {
            return this.passId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MmdpGuest getGuest() {
            return this.guest;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MmdpPassTheme getThemeInformation() {
            return this.themeInformation;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPlaceholderDrawable() {
            return this.placeholderDrawable;
        }

        @NotNull
        public final Function1<Model, Unit> component5() {
            return this.changeDesignListener;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final PassContentDescription getPassContentDescription() {
            return this.passContentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MmdpAccessibilityText getChangeDesignButton() {
            return this.changeDesignButton;
        }

        @NotNull
        public final Model copy(@NotNull String passId, @NotNull MmdpGuest guest, @Nullable MmdpPassTheme themeInformation, int placeholderDrawable, @NotNull Function1<? super Model, Unit> changeDesignListener, @NotNull PassContentDescription passContentDescription, @NotNull MmdpAccessibilityText changeDesignButton) {
            Intrinsics.checkNotNullParameter(passId, "passId");
            Intrinsics.checkNotNullParameter(guest, "guest");
            Intrinsics.checkNotNullParameter(changeDesignListener, "changeDesignListener");
            Intrinsics.checkNotNullParameter(passContentDescription, "passContentDescription");
            Intrinsics.checkNotNullParameter(changeDesignButton, "changeDesignButton");
            return new Model(passId, guest, themeInformation, placeholderDrawable, changeDesignListener, passContentDescription, changeDesignButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.passId, model.passId) && Intrinsics.areEqual(this.guest, model.guest) && Intrinsics.areEqual(this.themeInformation, model.themeInformation) && this.placeholderDrawable == model.placeholderDrawable && Intrinsics.areEqual(this.changeDesignListener, model.changeDesignListener) && Intrinsics.areEqual(this.passContentDescription, model.passContentDescription) && Intrinsics.areEqual(this.changeDesignButton, model.changeDesignButton);
        }

        @NotNull
        public final MmdpAccessibilityText getChangeDesignButton() {
            return this.changeDesignButton;
        }

        @NotNull
        public final Function1<Model, Unit> getChangeDesignListener() {
            return this.changeDesignListener;
        }

        @NotNull
        public final MmdpGuest getGuest() {
            return this.guest;
        }

        @NotNull
        public final PassContentDescription getPassContentDescription() {
            return this.passContentDescription;
        }

        @NotNull
        public final String getPassId() {
            return this.passId;
        }

        public final int getPlaceholderDrawable() {
            return this.placeholderDrawable;
        }

        @Nullable
        public final MmdpPassTheme getThemeInformation() {
            return this.themeInformation;
        }

        public int getViewType() {
            return 501;
        }

        public int hashCode() {
            int iHashCode = ((this.passId.hashCode() * 31) + this.guest.hashCode()) * 31;
            MmdpPassTheme mmdpPassTheme = this.themeInformation;
            return ((((((((iHashCode + (mmdpPassTheme == null ? 0 : mmdpPassTheme.hashCode())) * 31) + Integer.hashCode(this.placeholderDrawable)) * 31) + this.changeDesignListener.hashCode()) * 31) + this.passContentDescription.hashCode()) * 31) + this.changeDesignButton.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.passId, ((Model) other).passId);
        }

        @NotNull
        public String toString() {
            return "Model(passId=" + this.passId + ", guest=" + this.guest + ", themeInformation=" + this.themeInformation + ", placeholderDrawable=" + this.placeholderDrawable + ", changeDesignListener=" + this.changeDesignListener + ", passContentDescription=" + this.passContentDescription + ", changeDesignButton=" + this.changeDesignButton + ")";
        }
    }

    @Inject
    public GuestDigitalPassDelegateAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public DigitalPassHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DigitalPassHolder(parent);
    }

    public void onBindViewHolder(@NotNull DigitalPassHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
