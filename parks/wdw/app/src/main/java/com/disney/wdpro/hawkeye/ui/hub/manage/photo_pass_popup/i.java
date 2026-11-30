package com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0002?@B/\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u000fJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010&R\u0016\u0010'\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010)R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\r0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010.R\u0019\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020,078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020/078F¢\u0006\u0006\u001a\u0004\b;\u00109R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\r078F¢\u0006\u0006\u001a\u0004\b=\u00109¨\u0006A"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i;", "Landroidx/lifecycle/r1;", "Lhr/b;", "Lhs/a;", "screenContentRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/f;", "unlinkProductUseCase", "Llx/b;", "analyticsHelper", "<init>", "(Lhr/b;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/f;Llx/b;)V", "", "B", "()V", "E", "D", "Lhs/a$d;", "selectedOption", "L", "(Lhs/a$d;)V", "", uy.c.EXTERNAL_NUMBER, "Lhs/a$e;", "errorBannerContent", "M", "(Ljava/lang/String;Lhs/a$e;)V", "onCancelClicked", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "F", "(Ljava/lang/String;Lhs/a$e;)Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;", "params", "K", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;)V", "onBackPressed", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/f;", "Llx/b;", "screenContent", "Lhs/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;", "Lhs/a$d;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$a;", "_composeScreenState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b;", "_unlinkState", "_cancel", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "I", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Landroidx/lifecycle/m0;", "getComposeScreenState", "()Landroidx/lifecycle/m0;", "composeScreenState", "J", "unlinkState", "H", "cancel", "a", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<Unit> _cancel;

    @NotNull
    private final r0<a> _composeScreenState;

    @NotNull
    private final r0<b> _unlinkState;

    @NotNull
    private final lx.b analyticsHelper;
    private HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams params;

    @Nullable
    private final hs.a screenContent;

    @Nullable
    private final TextWithAccessibility screenTitle;

    @Nullable
    private hs.a.d selectedOption;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f unlinkProductUseCase;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$a;", "", "<init>", "()V", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$a$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b(\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b0\u00101R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010/\u001a\u0004\b2\u00101R#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u00103\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ResortConfigurationModel.HEADER_TITLE_KEY, "headerSubtitle", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "headerAsset", "unlinkCtaText", "cancelCtaText", "Lhs/a$d;", "selectedOption", "", "listOptions", "Lkotlin/Function0;", "", "onUnlinkCtaClickListener", "onCancelCtaClickListener", "Lkotlin/Function1;", "onOptionChanged", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lhs/a$d;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "j", "a", "Lhs/a$d;", "i", "()Lhs/a$d;", "Ljava/util/List;", "e", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function0;", "h", "()Lkotlin/jvm/functions/Function0;", "f", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayOptions extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility cancelCtaText;

            @NotNull
            private final MAAssetType headerAsset;

            @NotNull
            private final TextWithAccessibility headerSubtitle;

            @NotNull
            private final TextWithAccessibility headerTitle;

            @NotNull
            private final List<hs.a.d> listOptions;

            @NotNull
            private final Function0<Unit> onCancelCtaClickListener;

            @NotNull
            private final Function1<hs.a.d, Unit> onOptionChanged;

            @NotNull
            private final Function0<Unit> onUnlinkCtaClickListener;

            @Nullable
            private final hs.a.d selectedOption;

            @NotNull
            private final TextWithAccessibility unlinkCtaText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayOptions(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @Nullable hs.a.d dVar, @NotNull List<hs.a.d> list, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function1<? super hs.a.d, Unit> function2) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, ResortConfigurationModel.HEADER_TITLE_KEY);
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "headerSubtitle");
                Intrinsics.checkNotNullParameter(mAAssetType, "headerAsset");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "unlinkCtaText");
                Intrinsics.checkNotNullParameter(textWithAccessibility4, "cancelCtaText");
                Intrinsics.checkNotNullParameter(list, "listOptions");
                Intrinsics.checkNotNullParameter(function0, "onUnlinkCtaClickListener");
                Intrinsics.checkNotNullParameter(function1, "onCancelCtaClickListener");
                Intrinsics.checkNotNullParameter(function2, "onOptionChanged");
                this.headerTitle = textWithAccessibility;
                this.headerSubtitle = textWithAccessibility2;
                this.headerAsset = mAAssetType;
                this.unlinkCtaText = textWithAccessibility3;
                this.cancelCtaText = textWithAccessibility4;
                this.selectedOption = dVar;
                this.listOptions = list;
                this.onUnlinkCtaClickListener = function0;
                this.onCancelCtaClickListener = function1;
                this.onOptionChanged = function2;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getCancelCtaText() {
                return this.cancelCtaText;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final MAAssetType getHeaderAsset() {
                return this.headerAsset;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getHeaderSubtitle() {
                return this.headerSubtitle;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final TextWithAccessibility getHeaderTitle() {
                return this.headerTitle;
            }

            @NotNull
            public final List<hs.a.d> e() {
                return this.listOptions;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DisplayOptions)) {
                    return false;
                }
                DisplayOptions displayOptions = (DisplayOptions) other;
                return Intrinsics.areEqual(this.headerTitle, displayOptions.headerTitle) && Intrinsics.areEqual(this.headerSubtitle, displayOptions.headerSubtitle) && Intrinsics.areEqual(this.headerAsset, displayOptions.headerAsset) && Intrinsics.areEqual(this.unlinkCtaText, displayOptions.unlinkCtaText) && Intrinsics.areEqual(this.cancelCtaText, displayOptions.cancelCtaText) && Intrinsics.areEqual(this.selectedOption, displayOptions.selectedOption) && Intrinsics.areEqual(this.listOptions, displayOptions.listOptions) && Intrinsics.areEqual(this.onUnlinkCtaClickListener, displayOptions.onUnlinkCtaClickListener) && Intrinsics.areEqual(this.onCancelCtaClickListener, displayOptions.onCancelCtaClickListener) && Intrinsics.areEqual(this.onOptionChanged, displayOptions.onOptionChanged);
            }

            @NotNull
            public final Function0<Unit> f() {
                return this.onCancelCtaClickListener;
            }

            @NotNull
            public final Function1<hs.a.d, Unit> g() {
                return this.onOptionChanged;
            }

            @NotNull
            public final Function0<Unit> h() {
                return this.onUnlinkCtaClickListener;
            }

            public int hashCode() {
                int iHashCode = ((((((((this.headerTitle.hashCode() * 31) + this.headerSubtitle.hashCode()) * 31) + this.headerAsset.hashCode()) * 31) + this.unlinkCtaText.hashCode()) * 31) + this.cancelCtaText.hashCode()) * 31;
                hs.a.d dVar = this.selectedOption;
                return ((((((((iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31) + this.listOptions.hashCode()) * 31) + this.onUnlinkCtaClickListener.hashCode()) * 31) + this.onCancelCtaClickListener.hashCode()) * 31) + this.onOptionChanged.hashCode();
            }

            @Nullable
            /* JADX INFO: renamed from: i, reason: from getter */
            public final hs.a.d getSelectedOption() {
                return this.selectedOption;
            }

            @NotNull
            /* JADX INFO: renamed from: j, reason: from getter */
            public final TextWithAccessibility getUnlinkCtaText() {
                return this.unlinkCtaText;
            }

            @NotNull
            public String toString() {
                return "DisplayOptions(headerTitle=" + this.headerTitle + ", headerSubtitle=" + this.headerSubtitle + ", headerAsset=" + this.headerAsset + ", unlinkCtaText=" + this.unlinkCtaText + ", cancelCtaText=" + this.cancelCtaText + ", selectedOption=" + this.selectedOption + ", listOptions=" + this.listOptions + ", onUnlinkCtaClickListener=" + this.onUnlinkCtaClickListener + ", onCancelCtaClickListener=" + this.onCancelCtaClickListener + ", onOptionChanged=" + this.onOptionChanged + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b;", "", "<init>", "()V", "b", "c", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i$b$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnlinkFailed extends b {
            public static final int $stable = 8;

            @NotNull
            private final MABannerConfig bannerConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnlinkFailed(@NotNull MABannerConfig mABannerConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
                this.bannerConfig = mABannerConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnlinkFailed) && Intrinsics.areEqual(this.bannerConfig, ((UnlinkFailed) other).bannerConfig);
            }

            public int hashCode() {
                return this.bannerConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnlinkFailed(bannerConfig=" + this.bannerConfig + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnlinkLoading extends b {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnlinkLoading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
                this.text = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getText() {
                return this.text;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnlinkLoading) && Intrinsics.areEqual(this.text, ((UnlinkLoading) other).text);
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnlinkLoading(text=" + this.text + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.i$b$c, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/i$b;", "", uy.c.EXTERNAL_NUMBER, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnlinkSuccess extends b {
            public static final int $stable = 0;

            @NotNull
            private final String externalNumber;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnlinkSuccess(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, uy.c.EXTERNAL_NUMBER);
                this.externalNumber = str;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getExternalNumber() {
                return this.externalNumber;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnlinkSuccess) && Intrinsics.areEqual(this.externalNumber, ((UnlinkSuccess) other).externalNumber);
            }

            public int hashCode() {
                return this.externalNumber.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnlinkSuccess(externalNumber=" + this.externalNumber + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
        c(Object obj) {
            super(0, obj, i.class, "onCancelClicked", "onCancelClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m431invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m431invoke() {
            ((i) ((CallableReference) this).receiver).onCancelClicked();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<hs.a.d, Unit> {
        d(Object obj) {
            super(1, obj, i.class, "onOptionChanged", "onOptionChanged(Lcom/disney/wdpro/hawkeye/cms/manage/photo_pass_popup/HawkeyePhotoPassPopupContent$HawkeyePhotoPassPopupOption;)V", 0);
        }

        public final void a(hs.a.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "p0");
            ((i) ((CallableReference) this).receiver).L(dVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((hs.a.d) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.HawkeyePhotoPassPopupModalViewModel$onUnlinkClicked$1", f = "HawkeyePhotoPassPopupModalViewModel.kt", i = {0}, l = {125}, m = "invokeSuspend", n = {"transferPhotosWithBand"}, s = {"L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ hs.a.e $errorBannerContent;
        final /* synthetic */ String $externalNumber;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, hs.a.e eVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$externalNumber = str;
            this.$errorBannerContent = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new e(this.$externalNumber, this.$errorBannerContent, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Boolean bool;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                hs.a.d dVar = i.this.selectedOption;
                Boolean boolBoxBoolean = dVar != null ? Boxing.boxBoolean(dVar.c()) : null;
                if (boolBoxBoolean != null) {
                    i.this.E();
                    com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f fVar = i.this.unlinkProductUseCase;
                    String str = this.$externalNumber;
                    this.L$0 = boolBoxBoolean;
                    this.label = 1;
                    Object objA = fVar.a(str, boolBoxBoolean, this);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bool = boolBoxBoolean;
                    obj = objA;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bool = (Boolean) this.L$0;
            ResultKt.throwOnFailure(obj);
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                i.this._unlinkState.setValue(new b.UnlinkSuccess(this.$externalNumber));
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                i.this._unlinkState.setValue(new b.UnlinkFailed(i.this.F(this.$externalNumber, this.$errorBannerContent)));
            }
            if (bool.booleanValue()) {
                i.this.analyticsHelper.e();
            } else {
                i.this.analyticsHelper.d();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public i(@NotNull hr.b<hs.a> bVar, @NotNull o oVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f fVar, @NotNull lx.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "screenContentRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(fVar, "unlinkProductUseCase");
        Intrinsics.checkNotNullParameter(bVar2, "analyticsHelper");
        this.unlinkProductUseCase = fVar;
        this.analyticsHelper = bVar2;
        hs.a aVar = (hs.a) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar.getContent(), oVar);
        this.screenContent = aVar;
        this._composeScreenState = new r0<>();
        this._unlinkState = new r0<>();
        this._cancel = new r0<>();
        this.screenTitle = aVar != null ? aVar.h() : null;
    }

    private final void B() {
        hs.a aVar = this.screenContent;
        if (aVar != null) {
            r0<a> r0Var = this._composeScreenState;
            TextWithAccessibility textWithAccessibilityE = aVar.e();
            TextWithAccessibility textWithAccessibilityD = aVar.d();
            MAAssetType mAAssetTypeC = aVar.c();
            TextWithAccessibility textWithAccessibilityA = aVar.a().a();
            TextWithAccessibility textWithAccessibilityB = aVar.a().b();
            hs.a.d dVarI = aVar.i();
            this.selectedOption = dVarI;
            Unit unit = Unit.INSTANCE;
            r0Var.setValue(new a.DisplayOptions(textWithAccessibilityE, textWithAccessibilityD, mAAssetTypeC, textWithAccessibilityA, textWithAccessibilityB, dVarI, aVar.f(), new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.h
                public final Object invoke() {
                    return i.C(this.a);
                }
            }, new c(this), new d(this)));
        }
        this.analyticsHelper.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(i iVar) {
        HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams photoPassPopUpParams = iVar.params;
        if (photoPassPopUpParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            photoPassPopUpParams = null;
        }
        iVar.M(photoPassPopUpParams.getExternalNumber(), iVar.screenContent.b().a());
        return Unit.INSTANCE;
    }

    private final void D() {
        hs.a.b bVarB;
        hs.a aVar = this.screenContent;
        HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams photoPassPopUpParams = null;
        hs.a.e eVarA = (aVar == null || (bVarB = aVar.b()) == null) ? null : bVarB.a();
        if (eVarA != null) {
            r0<b> r0Var = this._unlinkState;
            HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams photoPassPopUpParams2 = this.params;
            if (photoPassPopUpParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
            } else {
                photoPassPopUpParams = photoPassPopUpParams2;
            }
            r0Var.setValue(new b.UnlinkFailed(F(photoPassPopUpParams.getExternalNumber(), eVarA)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        hs.a aVar = this.screenContent;
        if (aVar != null) {
            this._unlinkState.setValue(new b.UnlinkLoading(aVar.g().a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MABannerConfig F(final String externalNumber, final hs.a.e errorBannerContent) {
        return new MABannerConfig(errorBannerContent.a().getText(), errorBannerContent.b().getText(), new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.g
            public final Object invoke(Object obj) {
                return i.G(this.a, externalNumber, errorBannerContent, (MABannerAction) obj);
            }
        }), (Throwable) null, 8, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(i iVar, String str, hs.a.e eVar, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        if (mABannerAction instanceof MABannerAction.Retry) {
            iVar.M(str, eVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(hs.a.d selectedOption) {
        this.selectedOption = selectedOption;
    }

    private final void M(String externalNumber, hs.a.e errorBannerContent) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(externalNumber, errorBannerContent, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCancelClicked() {
        this._cancel.setValue(Unit.INSTANCE);
        this.analyticsHelper.a();
    }

    @NotNull
    public final m0<Unit> H() {
        return this._cancel;
    }

    @Nullable
    /* JADX INFO: renamed from: I, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final m0<b> J() {
        return this._unlinkState;
    }

    public final void K(@NotNull HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        if (this.screenContent == null) {
            D();
        } else {
            B();
        }
    }

    @NotNull
    public final m0<a> getComposeScreenState() {
        return this._composeScreenState;
    }

    public final void onBackPressed() {
        this.analyticsHelper.a();
    }
}
