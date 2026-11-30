package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import be.b0;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.ConversionUtilsKt;
import com.disney.wdpro.eservices_ui.commons.utils.URLSpanNoUnderline;
import com.disney.wdpro.eservices_ui.databinding.DirectToRoomAncillaryLinksBinding;
import com.disney.wdpro.eservices_ui.databinding.DirectToRoomBrandingBinding;
import com.disney.wdpro.eservices_ui.databinding.DirectToRoomInfoBinding;
import com.disney.wdpro.eservices_ui.databinding.DirectToRoomNextStepBinding;
import com.disney.wdpro.eservices_ui.databinding.DirectToRoomWelcomeMomentBinding;
import com.disney.wdpro.eservices_ui.databinding.ErrorViewBinding;
import com.disney.wdpro.eservices_ui.resort.dto.Branding;
import com.disney.wdpro.eservices_ui.resort.dto.DTRError;
import com.disney.wdpro.eservices_ui.resort.dto.HelperDetails;
import com.disney.wdpro.eservices_ui.resort.dto.Link;
import com.disney.wdpro.eservices_ui.resort.dto.NextStep;
import com.disney.wdpro.eservices_ui.resort.dto.WelcomeMoment;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.DirectToRoomAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.DirectToRoomItem;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 &2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004'()&B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0019\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomAdapterViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/DirectToRoomItem;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/DirectToRoomAdapterPresenter;", "presenter", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/DirectToRoomAdapterPresenter;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomAdapterViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomAdapterViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/DirectToRoomItem;)V", "onDtrError", "()V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", MMEConstants.ML_MODEL, "onDtrReloadSuccess", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;", "listener", "setListener", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;)V", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$WelcomeMomentListener;", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$WelcomeMomentListener;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/DirectToRoomAdapterPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/DirectToRoomAdapterPresenter;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;", "welcomeMomentListener", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$WelcomeMomentListener;", "", "retryPressed", "Z", "Companion", "DirectToRoomAdapterViewHolder", "DirectToRoomDeepLinkListener", "WelcomeMomentListener", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DirectToRoomAdapter implements com.disney.wdpro.commons.adapter.c<DirectToRoomAdapterViewHolder, DirectToRoomItem> {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String TEXT_ACCESSIBILITY_BUTTON = ", Button";

    @Nullable
    private DirectToRoomDeepLinkListener listener;

    @NotNull
    private final DirectToRoomAdapterPresenter presenter;
    private boolean retryPressed;

    @Nullable
    private WelcomeMomentListener welcomeMomentListener;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$Companion;", "", "<init>", "()V", "TEXT_ACCESSIBILITY_BUTTON", "", "EMPTY_STRING", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0096\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\u001fJ\u000f\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010\u001fJ\u0017\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010\u00112\u0006\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010\u00112\u0006\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010+J\u0019\u0010.\u001a\u0004\u0018\u00010\u00112\u0006\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010+J\u000f\u0010/\u001a\u00020\u0016H\u0016¢\u0006\u0004\b/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/DirectToRoomView;", "Lcom/disney/wdpro/eservices_ui/databinding/DirectToRoomInfoBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter;Lcom/disney/wdpro/eservices_ui/databinding/DirectToRoomInfoBinding;)V", "", "descriptionText", "Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickListener;", "onClickListener", "Landroid/content/Context;", "context", "Landroid/text/Spannable;", "getDescriptionSpannableText", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickListener;Landroid/content/Context;)Landroid/text/Spannable;", "animationString", "", "showWelcomeMomentAnimation", "(Ljava/lang/String;)V", "", "reloadable", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;", ResortConfigurationModel.ERROR_KEY, "showError", "(ZLcom/disney/wdpro/eservices_ui/resort/dto/DTRError;)V", "Lcom/disney/wdpro/eservices_ui/resort/dto/WelcomeMoment;", "welcomeMoment", "showWelcomeMoment", "(Lcom/disney/wdpro/eservices_ui/resort/dto/WelcomeMoment;)V", "restartAnimation", "()V", "Lcom/disney/wdpro/eservices_ui/resort/dto/HelperDetails;", "helperDetails", "showHelperDetails", "(Lcom/disney/wdpro/eservices_ui/resort/dto/HelperDetails;)V", "onWelcomeMomentLinkTap", "showLoading", "isDtrEnabled", "clear", "(Z)V", "videoURL", "onBrandingLinkTap", "(Ljava/lang/String;)Lkotlin/Unit;", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "onAncillaryLinkTap", "onNextStepLinkTap", "getDTRError", "()Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;", "Lcom/disney/wdpro/eservices_ui/databinding/DirectToRoomInfoBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/databinding/DirectToRoomInfoBinding;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDirectToRoomAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DirectToRoomAdapter.kt\ncom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomAdapterViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,250:1\n1#2:251\n1563#3:252\n1634#3,3:253\n*S KotlinDebug\n*F\n+ 1 DirectToRoomAdapter.kt\ncom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomAdapterViewHolder\n*L\n205#1:252\n205#1:253,3\n*E\n"})
    public class DirectToRoomAdapterViewHolder extends RecyclerView.g0 implements DirectToRoomView {

        @NotNull
        private final DirectToRoomInfoBinding binding;
        final /* synthetic */ DirectToRoomAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DirectToRoomAdapterViewHolder(@NotNull DirectToRoomAdapter directToRoomAdapter, DirectToRoomInfoBinding directToRoomInfoBinding) {
            super(directToRoomInfoBinding.getRoot());
            Intrinsics.checkNotNullParameter(directToRoomInfoBinding, "binding");
            this.this$0 = directToRoomAdapter;
            this.binding = directToRoomInfoBinding;
        }

        private final Spannable getDescriptionSpannableText(String descriptionText, URLSpanNoUnderline.OnClickListener onClickListener, Context context) {
            Spanned spannedA = v4.b.a(descriptionText, 0);
            Intrinsics.checkNotNullExpressionValue(spannedA, "fromHtml(...)");
            return URLSpanNoUnderline.Companion.replaceURLSpans((Spannable) spannedA, androidx.core.content.a.getColor(context, R.color.snowball_active_blue), context.getResources().getDimension(R.dimen.font_size_B1), Typeface.create(com.disney.wdpro.support.font.a.e(context), 1), onClickListener);
        }

        static /* synthetic */ Spannable getDescriptionSpannableText$default(DirectToRoomAdapterViewHolder directToRoomAdapterViewHolder, String str, URLSpanNoUnderline.OnClickListener onClickListener, Context context, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDescriptionSpannableText");
            }
            if ((i & 2) != 0) {
                onClickListener = null;
            }
            return directToRoomAdapterViewHolder.getDescriptionSpannableText(str, onClickListener, context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showError$lambda$0$0$0(DirectToRoomAdapter directToRoomAdapter, View view) {
            if (directToRoomAdapter.retryPressed) {
                return;
            }
            directToRoomAdapter.getPresenter().reload();
            DirectToRoomDeepLinkListener directToRoomDeepLinkListener = directToRoomAdapter.listener;
            if (directToRoomDeepLinkListener != null) {
                directToRoomDeepLinkListener.onReload();
            }
            directToRoomAdapter.retryPressed = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showHelperDetails$lambda$0$0$0(DirectToRoomAdapter directToRoomAdapter, View view) {
            directToRoomAdapter.getPresenter().onBrandingLinkTap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showHelperDetails$lambda$0$1$0(DirectToRoomAdapter directToRoomAdapter, View view) {
            directToRoomAdapter.getPresenter().onNextStepLinkTap();
        }

        private final void showWelcomeMomentAnimation(String animationString) {
            final LottieAnimationView lottieAnimationView = this.binding.welcomeMoment.lottieView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "lottieView");
            if (lottieAnimationView.s()) {
                lottieAnimationView.l();
            }
            if (lottieAnimationView.getAnimation() != null) {
                lottieAnimationView.clearAnimation();
            }
            lottieAnimationView.setVisibility(0);
            v.D(animationString, (String) null).d(new b0() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.a
                public final void onResult(Object obj) {
                    DirectToRoomAdapter.DirectToRoomAdapterViewHolder.showWelcomeMomentAnimation$lambda$0$1(lottieAnimationView, (be.j) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showWelcomeMomentAnimation$lambda$0$1(LottieAnimationView lottieAnimationView, be.j jVar) {
            if (jVar != null) {
                lottieAnimationView.setComposition(jVar);
            }
            lottieAnimationView.u();
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        public void clear(boolean isDtrEnabled) {
            FrameLayout frameLayout = this.binding.dtrContainer;
            IntRange intRangeUntil = RangesKt.until(0, frameLayout.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                frameLayout.getChildAt(it.nextInt()).setVisibility(8);
                arrayList.add(Unit.INSTANCE);
            }
            if (isDtrEnabled) {
                return;
            }
            this.binding.startHubBar.setVisibility(8);
            this.binding.endHubBar.setVisibility(8);
        }

        @NotNull
        public final DirectToRoomInfoBinding getBinding() {
            return this.binding;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        @NotNull
        public DTRError getDTRError() {
            return new DTRError(null, GlueTextUtilKt.asEServicesGlueText(((RecyclerView.g0) this).itemView.getContext().getString(R.string.cb_general_service_error_banner_message)), GlueTextUtilKt.asEServicesGlueText(((RecyclerView.g0) this).itemView.getContext().getString(R.string.try_again_label)), GlueTextUtilKt.asEServicesGlueText(((RecyclerView.g0) this).itemView.getContext().getString(R.string.try_again_label_content_description)));
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        @Nullable
        public Unit onAncillaryLinkTap(@NotNull String deepLink) {
            Intrinsics.checkNotNullParameter(deepLink, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
            DirectToRoomDeepLinkListener directToRoomDeepLinkListener = this.this$0.listener;
            if (directToRoomDeepLinkListener == null) {
                return null;
            }
            directToRoomDeepLinkListener.onAncillaryLinkTap(deepLink);
            return Unit.INSTANCE;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        @Nullable
        public Unit onBrandingLinkTap(@NotNull String videoURL) {
            Intrinsics.checkNotNullParameter(videoURL, "videoURL");
            DirectToRoomDeepLinkListener directToRoomDeepLinkListener = this.this$0.listener;
            if (directToRoomDeepLinkListener == null) {
                return null;
            }
            directToRoomDeepLinkListener.onBrandingLinkTap(videoURL);
            return Unit.INSTANCE;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        @Nullable
        public Unit onNextStepLinkTap(@NotNull String deepLink) {
            Intrinsics.checkNotNullParameter(deepLink, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
            DirectToRoomDeepLinkListener directToRoomDeepLinkListener = this.this$0.listener;
            if (directToRoomDeepLinkListener == null) {
                return null;
            }
            directToRoomDeepLinkListener.onNextStepLinkTap(deepLink);
            return Unit.INSTANCE;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        public void onWelcomeMomentLinkTap() {
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        public void restartAnimation() {
            this.binding.welcomeMoment.lottieView.u();
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        public void showError(boolean reloadable, @Nullable DTRError error) {
            String action;
            String actionContentDescription;
            ErrorViewBinding errorViewBinding = this.binding.errorView;
            final DirectToRoomAdapter directToRoomAdapter = this.this$0;
            errorViewBinding.errorMessage.setText(error != null ? error.getMessage() : null);
            if (reloadable) {
                RelativeLayout relativeLayout = errorViewBinding.errorAction;
                TextView textView = errorViewBinding.errorActionIcon;
                String string = relativeLayout.getContext().getString(R.string.refresh_icon);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                textView.setText(ConversionUtilsKt.iconToHex(string));
                TextView textView2 = errorViewBinding.errorActionMessage;
                String str = "";
                if (error == null || (action = error.getAction()) == null) {
                    action = "";
                }
                textView2.setText(action);
                TextView textView3 = errorViewBinding.errorActionMessage;
                if (error != null && (actionContentDescription = error.getActionContentDescription()) != null) {
                    str = actionContentDescription;
                }
                textView3.setContentDescription(str);
                relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DirectToRoomAdapter.DirectToRoomAdapterViewHolder.showError$lambda$0$0$0(directToRoomAdapter, view);
                    }
                });
                Unit unit = Unit.INSTANCE;
                relativeLayout.setVisibility(0);
                Intrinsics.checkNotNullExpressionValue(relativeLayout, "apply(...)");
            } else {
                errorViewBinding.errorAction.setVisibility(8);
                Unit unit2 = Unit.INSTANCE;
            }
            errorViewBinding.getRoot().setVisibility(0);
            directToRoomAdapter.retryPressed = false;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        public void showHelperDetails(@NotNull HelperDetails helperDetails) {
            String description;
            Intrinsics.checkNotNullParameter(helperDetails, "helperDetails");
            DirectToRoomInfoBinding directToRoomInfoBinding = this.binding;
            final DirectToRoomAdapter directToRoomAdapter = this.this$0;
            directToRoomInfoBinding.helperDetails.getRoot().setVisibility(0);
            DirectToRoomBrandingBinding directToRoomBrandingBinding = directToRoomInfoBinding.helperDetails.branding;
            TextView textView = directToRoomBrandingBinding.txtBrandingTitle;
            Branding branding = helperDetails.getBranding();
            textView.setText(branding != null ? branding.getTitle() : null);
            TextView textView2 = directToRoomBrandingBinding.txtBrandingTitle;
            Branding branding2 = helperDetails.getBranding();
            textView2.setContentDescription(branding2 != null ? branding2.getTitle() : null);
            TextView textView3 = directToRoomBrandingBinding.txtBrandingDescription;
            Branding branding3 = helperDetails.getBranding();
            textView3.setText(branding3 != null ? branding3.getDescription() : null);
            TextView textView4 = directToRoomBrandingBinding.txtBrandingDescription;
            Branding branding4 = helperDetails.getBranding();
            textView4.setContentDescription(branding4 != null ? branding4.getDescription() : null);
            TextView textView5 = directToRoomBrandingBinding.txtBrandingLink;
            Branding branding5 = helperDetails.getBranding();
            textView5.setText(branding5 != null ? branding5.getCta() : null);
            TextView textView6 = directToRoomBrandingBinding.txtBrandingLink;
            Branding branding6 = helperDetails.getBranding();
            textView6.setContentDescription((branding6 != null ? branding6.getCta() : null) + DirectToRoomAdapter.TEXT_ACCESSIBILITY_BUTTON);
            directToRoomBrandingBinding.imgBrandingIcon.setImageDrawable(androidx.core.content.a.getDrawable(this.binding.getRoot().getContext(), R.drawable.ic_direct_to_room));
            directToRoomBrandingBinding.txtBrandingLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DirectToRoomAdapter.DirectToRoomAdapterViewHolder.showHelperDetails$lambda$0$0$0(directToRoomAdapter, view);
                }
            });
            DirectToRoomNextStepBinding directToRoomNextStepBinding = directToRoomInfoBinding.helperDetails.nextStep;
            TextView textView7 = directToRoomNextStepBinding.txtNextStepTitle;
            NextStep nextStep = helperDetails.getNextStep();
            textView7.setText(nextStep != null ? nextStep.getTitle() : null);
            TextView textView8 = directToRoomNextStepBinding.txtNextStepTitle;
            NextStep nextStep2 = helperDetails.getNextStep();
            textView8.setContentDescription(nextStep2 != null ? nextStep2.getTitle() : null);
            TextView textView9 = directToRoomNextStepBinding.txtNextStepDescription;
            NextStep nextStep3 = helperDetails.getNextStep();
            if (nextStep3 == null || (description = nextStep3.getDescription()) == null) {
                description = "";
            }
            textView9.setText(v4.b.a(description, 0));
            NextStep nextStep4 = helperDetails.getNextStep();
            String buttonText = nextStep4 != null ? nextStep4.getButtonText() : null;
            if (buttonText != null && !StringsKt.isBlank(buttonText)) {
                Button button = directToRoomNextStepBinding.nextStepButton;
                NextStep nextStep5 = helperDetails.getNextStep();
                button.setText(nextStep5 != null ? nextStep5.getButtonText() : null);
                Button button2 = directToRoomNextStepBinding.nextStepButton;
                NextStep nextStep6 = helperDetails.getNextStep();
                button2.setContentDescription(nextStep6 != null ? nextStep6.getButtonText() : null);
                directToRoomNextStepBinding.nextStepButton.setVisibility(0);
                directToRoomNextStepBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DirectToRoomAdapter.DirectToRoomAdapterViewHolder.showHelperDetails$lambda$0$1$0(directToRoomAdapter, view);
                    }
                });
            }
            NextStep nextStep7 = helperDetails.getNextStep();
            String icon = nextStep7 != null ? nextStep7.getIcon() : null;
            if (icon != null && !StringsKt.isBlank(icon)) {
                TextView textView10 = directToRoomNextStepBinding.imgNextStep;
                NextStep nextStep8 = helperDetails.getNextStep();
                String icon2 = nextStep8 != null ? nextStep8.getIcon() : null;
                Intrinsics.checkNotNull(icon2, "null cannot be cast to non-null type kotlin.String");
                textView10.setText(ConversionUtilsKt.iconToHex(icon2));
                directToRoomNextStepBinding.imgNextStep.setVisibility(0);
            }
            LinearLayout linearLayout = DirectToRoomAncillaryLinksBinding.bind(directToRoomInfoBinding.helperDetails.getRoot()).ancillaryLinksList;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "ancillaryLinksList");
            List<Link> links = helperDetails.getLinks();
            if (links == null) {
                links = CollectionsKt.emptyList();
            }
            DirectToRoomAncillaryLinksAdapter directToRoomAncillaryLinksAdapter = new DirectToRoomAncillaryLinksAdapter(links, new DirectToRoomAdapter$DirectToRoomAdapterViewHolder$showHelperDetails$1$adapter$1(directToRoomAdapter.getPresenter()));
            int itemCount = directToRoomAncillaryLinksAdapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                DirectToRoomAncillaryLinksAdapter.DirectToRoomAncillaryLinksAdapterViewHolder directToRoomAncillaryLinksAdapterViewHolderOnCreateViewHolder = directToRoomAncillaryLinksAdapter.onCreateViewHolder((ViewGroup) linearLayout, directToRoomAncillaryLinksAdapter.getItemViewType(i));
                directToRoomAncillaryLinksAdapter.onBindViewHolder(directToRoomAncillaryLinksAdapterViewHolderOnCreateViewHolder, i);
                ViewParent parent = ((RecyclerView.g0) this).itemView.getParent();
                if (parent != null) {
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) parent).removeView(((RecyclerView.g0) directToRoomAncillaryLinksAdapterViewHolderOnCreateViewHolder).itemView);
                }
                linearLayout.addView(((RecyclerView.g0) directToRoomAncillaryLinksAdapterViewHolderOnCreateViewHolder).itemView);
            }
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        public void showLoading() {
            this.binding.loadingIndicator.setVisibility(0);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.DirectToRoomView
        public void showWelcomeMoment(@NotNull WelcomeMoment welcomeMoment) {
            Intrinsics.checkNotNullParameter(welcomeMoment, "welcomeMoment");
            DirectToRoomInfoBinding directToRoomInfoBinding = this.binding;
            final DirectToRoomAdapter directToRoomAdapter = this.this$0;
            directToRoomInfoBinding.welcomeMoment.getRoot().setVisibility(0);
            String animation = welcomeMoment.getAnimation();
            if (animation != null && animation.length() > 0) {
                String animation2 = welcomeMoment.getAnimation();
                if (animation2 == null) {
                    animation2 = "";
                }
                showWelcomeMomentAnimation(animation2);
            }
            DirectToRoomWelcomeMomentBinding directToRoomWelcomeMomentBinding = directToRoomInfoBinding.welcomeMoment;
            directToRoomWelcomeMomentBinding.welcomeMomentTitle.setText(welcomeMoment.getTitle());
            TextView textView = directToRoomWelcomeMomentBinding.welcomeMomentDescription;
            String description = welcomeMoment.getDescription();
            String str = description != null ? description : "";
            URLSpanNoUnderline.OnClickListener onClickListener = new URLSpanNoUnderline.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter$DirectToRoomAdapterViewHolder$showWelcomeMoment$1$1$1$spannedDescription$1
                public void onClick() {
                    directToRoomAdapter.getPresenter().onWelcomeMomentLinkTap();
                }
            };
            Context context = directToRoomWelcomeMomentBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Spannable descriptionSpannableText = getDescriptionSpannableText(str, onClickListener, context);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(descriptionSpannableText, TextView.BufferType.SPANNABLE);
            WelcomeMomentListener welcomeMomentListener = directToRoomAdapter.welcomeMomentListener;
            if (welcomeMomentListener != null) {
                welcomeMomentListener.onWelcomeMomentEnabled();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0006H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;", "", "onWelcomeMomentLinkTap", "", "onAncillaryLinkTap", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "", "onBrandingLinkTap", "videoURL", "onNextStepLinkTap", "onReload", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DirectToRoomDeepLinkListener {
        void onAncillaryLinkTap(@NotNull String deepLink);

        void onBrandingLinkTap(@NotNull String videoURL);

        void onNextStepLinkTap(@NotNull String deepLink);

        void onReload();

        void onWelcomeMomentLinkTap();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$WelcomeMomentListener;", "", "onWelcomeMomentEnabled", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface WelcomeMomentListener {
        void onWelcomeMomentEnabled();
    }

    @Inject
    public DirectToRoomAdapter(@NotNull DirectToRoomAdapterPresenter directToRoomAdapterPresenter) {
        Intrinsics.checkNotNullParameter(directToRoomAdapterPresenter, "presenter");
        this.presenter = directToRoomAdapterPresenter;
    }

    @NotNull
    public final DirectToRoomAdapterPresenter getPresenter() {
        return this.presenter;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void onDtrError() {
        this.presenter.onModelError();
    }

    public final void onDtrReloadSuccess(@Nullable ResortReservationModel model) {
        this.presenter.onDtrReloadSuccess(model);
    }

    public final void setListener(@Nullable DirectToRoomDeepLinkListener listener) {
        this.listener = listener;
    }

    @NotNull
    public DirectToRoomAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DirectToRoomInfoBinding directToRoomInfoBindingInflate = DirectToRoomInfoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(directToRoomInfoBindingInflate, "inflate(...)");
        return new DirectToRoomAdapterViewHolder(this, directToRoomInfoBindingInflate);
    }

    public final void setListener(@Nullable WelcomeMomentListener listener) {
        this.welcomeMomentListener = listener;
    }

    public void onBindViewHolder(@NotNull DirectToRoomAdapterViewHolder holder, @NotNull DirectToRoomItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        this.presenter.setViewAndModel(holder, item.getResortReservationModel());
    }
}
