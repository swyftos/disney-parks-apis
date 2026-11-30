package com.disney.wdpro.park.linking;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facility.dto.DscribeMediaDTO;
import com.disney.wdpro.facility.model.LinkTabModule;
import com.disney.wdpro.facility.model.LinkToAccountModule;
import com.disney.wdpro.facility.model.MediaDetailInfo;
import com.disney.wdpro.facility.model.MediaLinkInfo;
import com.disney.wdpro.facility.model.TextProperties;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.linking.CameraActivity;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010!\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010IR\u0016\u0010K\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010FR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/park/linking/m;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Lcom/disney/wdpro/facility/model/LinkToAccountModule;", "linkToAccountModule", "Landroid/view/View;", "rootView", "", "q0", "(Lcom/disney/wdpro/facility/model/LinkToAccountModule;Landroid/view/View;)V", "m0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/support/util/w;", "mediaTypeUtil", "Lcom/disney/wdpro/support/util/w;", "l0", "()Lcom/disney/wdpro/support/util/w;", "setMediaTypeUtil", "(Lcom/disney/wdpro/support/util/w;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Lcom/disney/wdpro/park/linking/b0;", "linkingViewModel", "Lcom/disney/wdpro/park/linking/b0;", "Landroidx/recyclerview/widget/RecyclerView;", "mediaLinkInfoItemRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/support/views/HyperionButton;", "btnUseCamera", "Lcom/disney/wdpro/support/views/HyperionButton;", "Landroid/widget/ScrollView;", "cameraScrollView", "Landroid/widget/ScrollView;", "Landroid/widget/LinearLayout;", "cameraErrorContainer", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "cameraErrorMessage", "Landroid/widget/TextView;", "cameraErrorIcon", "cameraErrorIconContainer", "Lcom/disney/wdpro/park/adapters/f;", "mediaLinkInfoItemAdapter", "Lcom/disney/wdpro/park/adapters/f;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkingHubCameraFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkingHubCameraFragment.kt\ncom/disney/wdpro/park/linking/LinkingHubCameraFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
public final class m extends com.disney.wdpro.commons.f {
    private static final int LINKING_CAMERA_PERMISSION_REQUEST_CODE = 198765;
    private HyperionButton btnUseCamera;
    private LinearLayout cameraErrorContainer;
    private TextView cameraErrorIcon;
    private LinearLayout cameraErrorIconContainer;
    private TextView cameraErrorMessage;
    private ScrollView cameraScrollView;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private b0 linkingViewModel;

    @Nullable
    private com.disney.wdpro.park.adapters.f mediaLinkInfoItemAdapter;
    private RecyclerView mediaLinkInfoItemRecycleView;

    @Inject
    public com.disney.wdpro.support.util.w mediaTypeUtil;

    @Inject
    public u1.c viewModelFactory;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final void m0() {
        CameraActivity.a aVar = CameraActivity.Companion;
        com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
        String string = getString(z6.cb_linktoaccount_camera_screen_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strC = glueTextUtil.c(string);
        com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
        String string2 = getString(z6.cb_linktoaccount_looking_for_media);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strC2 = glueTextUtil2.c(string2);
        com.disney.wdpro.commons.utils.l glueTextUtil3 = getGlueTextUtil();
        String string3 = getString(z6.cb_linktoaccount_camera_confirmation_msg);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String strC3 = glueTextUtil3.c(string3);
        com.disney.wdpro.commons.utils.l glueTextUtil4 = getGlueTextUtil();
        String string4 = getString(z6.cb_linktoaccount_camera_confirmation_icon);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String strC4 = glueTextUtil4.c(string4);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(aVar.a(strC, strC2, strC3, strC4, contextRequireContext)).withAnimations(new SlidingUpAnimation()).w(com.disney.wdpro.aligator.d.STACK).v(aVar.b()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        ((com.disney.wdpro.commons.f) this).childNavigator.o(intentNavigationEntryM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(m mVar, View view, LinkToAccountModule linkToAccountModule) {
        mVar.q0(linkToAccountModule, view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(m mVar, b0.LinkError aVar) {
        if (aVar.getLinkingHubTabType() == y80.c.CAMERA_VIEW) {
            LinearLayout linearLayout = null;
            if (aVar.getDisplayErrorMessage()) {
                ScrollView scrollView = mVar.cameraScrollView;
                if (scrollView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraScrollView");
                    scrollView = null;
                }
                scrollView.smoothScrollTo(0, 0);
                LinearLayout linearLayout2 = mVar.cameraErrorContainer;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraErrorContainer");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(0);
                TextView textView = mVar.cameraErrorMessage;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraErrorMessage");
                    textView = null;
                }
                String strH = aVar.getMessage();
                if (strH == null) {
                    strH = "";
                }
                textView.setText(strH);
                TextView textView2 = mVar.cameraErrorMessage;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraErrorMessage");
                    textView2 = null;
                }
                SpannableString spannableString = new SpannableString(textView2.getText());
                TextView textView3 = mVar.cameraErrorMessage;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraErrorMessage");
                    textView3 = null;
                }
                TextView textView4 = mVar.cameraErrorMessage;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraErrorMessage");
                    textView4 = null;
                }
                textView3.setText(com.disney.wdpro.commons.utils.a0.f(spannableString, textView4));
                try {
                    TextView textView5 = mVar.cameraErrorMessage;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cameraErrorMessage");
                        textView5 = null;
                    }
                    textView5.setTextColor(Color.parseColor(aVar.getMessageColor()));
                } catch (Exception unused) {
                }
                String strC = com.disney.wdpro.support.util.p.c(aVar.getErrorIcon(), (String) null, 1, (Object) null);
                if (strC != null) {
                    try {
                        TextView textView6 = mVar.cameraErrorIcon;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cameraErrorIcon");
                            textView6 = null;
                        }
                        textView6.setTextColor(Color.parseColor(aVar.getErrorIconColor()));
                        LinearLayout linearLayout3 = mVar.cameraErrorIconContainer;
                        if (linearLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cameraErrorIconContainer");
                            linearLayout3 = null;
                        }
                        Drawable background = linearLayout3.getBackground();
                        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                        ((GradientDrawable) background).setColor(Color.parseColor(aVar.getErrorIconBackground()));
                    } catch (Exception unused2) {
                    }
                    TextView textView7 = mVar.cameraErrorIcon;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cameraErrorIcon");
                        textView7 = null;
                    }
                    textView7.setText(strC);
                    LinearLayout linearLayout4 = mVar.cameraErrorIconContainer;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cameraErrorIconContainer");
                    } else {
                        linearLayout = linearLayout4;
                    }
                    linearLayout.setVisibility(0);
                }
            } else {
                LinearLayout linearLayout5 = mVar.cameraErrorContainer;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraErrorContainer");
                } else {
                    linearLayout = linearLayout5;
                }
                linearLayout.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    private final void q0(final LinkToAccountModule linkToAccountModule, View rootView) {
        LinkTabModule camera;
        LinkTabModule.LinkCTA cta;
        TextProperties title;
        MediaDetailInfo mediaDetailInfo;
        DscribeMediaDTO media;
        LinkTabModule camera2;
        MediaDetailInfo mediaDetailInfo2;
        DscribeMediaDTO media2;
        LinkTabModule camera3;
        MediaDetailInfo mediaDetailInfo3;
        LinkTabModule camera4;
        MediaDetailInfo mediaDetailInfo4;
        LinkTabModule camera5;
        MediaLinkInfo mediaLinkInfo;
        LinkTabModule camera6;
        MediaLinkInfo mediaLinkInfo2;
        String linkString;
        LinkTabModule camera7;
        MediaLinkInfo mediaLinkInfo3;
        View view = null;
        List items = (linkToAccountModule == null || (camera7 = linkToAccountModule.getCamera()) == null || (mediaLinkInfo3 = camera7.getMediaLinkInfo()) == null) ? null : mediaLinkInfo3.getItems();
        this.mediaLinkInfoItemAdapter = items != null ? new com.disney.wdpro.park.adapters.f(items) : null;
        RecyclerView recyclerView = this.mediaLinkInfoItemRecycleView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaLinkInfoItemRecycleView");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.mediaLinkInfoItemAdapter);
        if (linkToAccountModule != null && (camera6 = linkToAccountModule.getCamera()) != null && (mediaLinkInfo2 = camera6.getMediaLinkInfo()) != null && (linkString = mediaLinkInfo2.getLinkString()) != null) {
            View viewFindViewById = rootView.findViewById(v6.link_main_entrance);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewFindViewById;
            SpannableString spannableString = new SpannableString(com.disney.wdpro.support.util.f0.n(linkString));
            com.disney.wdpro.commons.utils.a0.h(spannableString);
            spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(textView.getContext(), s6.link)), 0, spannableString.length(), 0);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        View viewFindViewById2 = rootView.findViewById(v6.camera_mediaLinkInfo_title);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById2).setText((linkToAccountModule == null || (camera5 = linkToAccountModule.getCamera()) == null || (mediaLinkInfo = camera5.getMediaLinkInfo()) == null) ? null : mediaLinkInfo.getTitle());
        View viewFindViewById3 = rootView.findViewById(v6.camera_mediadetailinfo_title);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById3).setText((linkToAccountModule == null || (camera4 = linkToAccountModule.getCamera()) == null || (mediaDetailInfo4 = camera4.getMediaDetailInfo()) == null) ? null : mediaDetailInfo4.getTitle());
        View viewFindViewById4 = rootView.findViewById(v6.camera_mediadetailinfo_subtitle);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById4).setText((linkToAccountModule == null || (camera3 = linkToAccountModule.getCamera()) == null || (mediaDetailInfo3 = camera3.getMediaDetailInfo()) == null) ? null : mediaDetailInfo3.getSubtitle());
        String url = (linkToAccountModule == null || (camera2 = linkToAccountModule.getCamera()) == null || (mediaDetailInfo2 = camera2.getMediaDetailInfo()) == null || (media2 = mediaDetailInfo2.getMedia()) == null) ? null : media2.getUrl();
        if (url != null && !StringsKt.isBlank(url)) {
            LinkTabModule camera8 = linkToAccountModule.getCamera();
            AnimatedImageView.d dVarA = l0().a((camera8 == null || (mediaDetailInfo = camera8.getMediaDetailInfo()) == null || (media = mediaDetailInfo.getMedia()) == null) ? null : media.type);
            AnimatedImageView.f fVar = new AnimatedImageView.f();
            if (dVarA == AnimatedImageView.d.LOTTIE) {
                fVar.k();
            }
            AnimatedImageView animatedImageViewFindViewById = rootView.findViewById(v6.camera_mediaLinkInfo_item_img);
            Intrinsics.checkNotNull(animatedImageViewFindViewById, "null cannot be cast to non-null type com.disney.wdpro.support.views.AnimatedImageView");
            animatedImageViewFindViewById.y(url, fVar, dVarA);
        }
        TextView textView2 = this.btnUseCamera;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnUseCamera");
            textView2 = null;
        }
        textView2.setText((linkToAccountModule == null || (camera = linkToAccountModule.getCamera()) == null || (cta = camera.getCta()) == null || (title = cta.getTitle()) == null) ? null : title.getText());
        View view2 = this.btnUseCamera;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnUseCamera");
        } else {
            view = view2;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.linking.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                m.r0(this.a, linkToAccountModule, view3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(m mVar, LinkToAccountModule linkToAccountModule, View view) {
        LinkTabModule camera;
        LinkTabModule.LinkCTA cta;
        String url;
        Intent intent = new Intent(mVar.getContext(), (Class<?>) FtueActivity.class);
        intent.setAction("ftue_start_lob");
        String strB = (linkToAccountModule == null || (camera = linkToAccountModule.getCamera()) == null || (cta = camera.getCta()) == null || (url = cta.getUrl()) == null) ? null : com.disney.wdpro.dash.couchbase.z.b(url, "feature");
        if (strB == null) {
            strB = "";
        }
        intent.putExtra("feature", strB);
        mVar.startActivityForResult(intent, LINKING_CAMERA_PERMISSION_REQUEST_CODE);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "";
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.support.util.w l0() {
        com.disney.wdpro.support.util.w wVar = this.mediaTypeUtil;
        if (wVar != null) {
            return wVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mediaTypeUtil");
        return null;
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == LINKING_CAMERA_PERMISSION_REQUEST_CODE && resultCode == -1) {
            m0();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.linkingViewModel = (b0) v1.f(requireActivity(), getViewModelFactory()).a(b0.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(x6.fragment_linking_hub_camera, container, false);
        HyperionButton hyperionButtonFindViewById = viewInflate.findViewById(v6.btn_use_camera);
        Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById, "findViewById(...)");
        this.btnUseCamera = hyperionButtonFindViewById;
        View viewFindViewById = viewInflate.findViewById(v6.cameraScrollView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.cameraScrollView = (ScrollView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(v6.cameraErrorContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cameraErrorContainer = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(v6.cameraErrorMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.cameraErrorMessage = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(v6.cameraErrorIcon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.cameraErrorIcon = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(v6.cameraErrorIconContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.cameraErrorIconContainer = (LinearLayout) viewFindViewById5;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(v6.media_items_list);
        Intrinsics.checkNotNull(recyclerViewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.mediaLinkInfoItemRecycleView = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaLinkInfoItemRecycleView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        AnimatedImageView animatedImageViewFindViewById = viewInflate.findViewById(v6.camera_mediaLinkInfo_item_img);
        Intrinsics.checkNotNull(animatedImageViewFindViewById, "null cannot be cast to non-null type com.disney.wdpro.support.views.AnimatedImageView");
        AnimatedImageView animatedImageView = animatedImageViewFindViewById;
        animatedImageView.getStaticImageView().setAdjustViewBounds(true);
        animatedImageView.getStaticImageView().getLayoutParams().height = -2;
        return viewInflate;
    }

    public void onViewCreated(@NotNull final View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        b0 b0Var = this.linkingViewModel;
        b0 b0Var2 = null;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var = null;
        }
        b0Var.K().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.disney.wdpro.park.linking.j
            public final Object invoke(Object obj) {
                return m.o0(this.a, view, (LinkToAccountModule) obj);
            }
        }));
        b0 b0Var3 = this.linkingViewModel;
        if (b0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
        } else {
            b0Var2 = b0Var3;
        }
        b0Var2.I().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.disney.wdpro.park.linking.k
            public final Object invoke(Object obj) {
                return m.p0(this.a, (b0.LinkError) obj);
            }
        }));
    }
}
