package l20;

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
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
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
import w00.h6;
import w00.k6;
import w00.m6;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010!\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010IR\u0016\u0010K\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010FR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Ll20/m;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Lcom/disney/wdpro/facility/model/LinkToAccountModule;", "linkToAccountModule", "Landroid/view/View;", "rootView", "", "x2", "(Lcom/disney/wdpro/facility/model/LinkToAccountModule;Landroid/view/View;)V", "u2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lv80/t;", "mediaTypeUtil", "Lv80/t;", "t2", "()Lv80/t;", "setMediaTypeUtil", "(Lv80/t;)V", "Lbp/l;", "glueTextUtil", "Lbp/l;", "s2", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Ll20/b0;", "linkingViewModel", "Ll20/b0;", "Landroidx/recyclerview/widget/RecyclerView;", "mediaLinkInfoItemRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/support/views/HyperionButton;", "btnUseCamera", "Lcom/disney/wdpro/support/views/HyperionButton;", "Landroid/widget/ScrollView;", "cameraScrollView", "Landroid/widget/ScrollView;", "Landroid/widget/LinearLayout;", "cameraErrorContainer", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "cameraErrorMessage", "Landroid/widget/TextView;", "cameraErrorIcon", "cameraErrorIconContainer", "Lz00/f;", "mediaLinkInfoItemAdapter", "Lz00/f;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkingHubCameraFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkingHubCameraFragment.kt\ncom/disney/wdpro/park/linking/LinkingHubCameraFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
public final class m extends com.disney.wdpro.commons.f {
    private HyperionButton btnUseCamera;
    private LinearLayout cameraErrorContainer;
    private TextView cameraErrorIcon;
    private LinearLayout cameraErrorIconContainer;
    private TextView cameraErrorMessage;
    private ScrollView cameraScrollView;

    @Inject
    public bp.l glueTextUtil;
    private b0 linkingViewModel;
    private z00.f mediaLinkInfoItemAdapter;
    private RecyclerView mediaLinkInfoItemRecycleView;

    @Inject
    public v80.t mediaTypeUtil;

    @Inject
    public u1.c viewModelFactory;
    public static final int $stable = 8;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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

    private final void u2() {
        CameraActivity.a aVar = CameraActivity.Companion;
        bp.l lVarS2 = s2();
        String string = getString(o6.cb_linktoaccount_camera_screen_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strC = lVarS2.c(string);
        bp.l lVarS3 = s2();
        String string2 = getString(o6.cb_linktoaccount_looking_for_media);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strC2 = lVarS3.c(string2);
        bp.l lVarS4 = s2();
        String string3 = getString(o6.cb_linktoaccount_camera_confirmation_msg);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String strC3 = lVarS4.c(string3);
        bp.l lVarS5 = s2();
        String string4 = getString(o6.cb_linktoaccount_camera_confirmation_icon);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String strC4 = lVarS5.c(string4);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(aVar.a(strC, strC2, strC3, strC4, contextRequireContext)).withAnimations(new SlidingUpAnimation()).u(com.disney.wdpro.aligator.d.STACK).t(aVar.b()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        ((com.disney.wdpro.commons.f) this).childNavigator.o(intentNavigationEntryM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v2(m mVar, View view, LinkToAccountModule linkToAccountModule) {
        mVar.x2(linkToAccountModule, view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w2(m mVar, b0.LinkError aVar) {
        if (aVar.getLinkingHubTabType() == n80.c.CAMERA_VIEW) {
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
                textView3.setText(bp.a0.f(spannableString, textView4));
                try {
                    TextView textView5 = mVar.cameraErrorMessage;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cameraErrorMessage");
                        textView5 = null;
                    }
                    textView5.setTextColor(Color.parseColor(aVar.getMessageColor()));
                } catch (Exception unused) {
                }
                String strC = v80.m.c(aVar.getErrorIcon(), (String) null, 1, (Object) null);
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

    private final void x2(final LinkToAccountModule linkToAccountModule, View rootView) {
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
        this.mediaLinkInfoItemAdapter = items != null ? new z00.f(items) : null;
        RecyclerView recyclerView = this.mediaLinkInfoItemRecycleView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaLinkInfoItemRecycleView");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.mediaLinkInfoItemAdapter);
        if (linkToAccountModule != null && (camera6 = linkToAccountModule.getCamera()) != null && (mediaLinkInfo2 = camera6.getMediaLinkInfo()) != null && (linkString = mediaLinkInfo2.getLinkString()) != null) {
            View viewFindViewById = rootView.findViewById(k6.link_main_entrance);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewFindViewById;
            SpannableString spannableString = new SpannableString(v80.b0.j(linkString));
            bp.a0.h(spannableString);
            spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(textView.getContext(), h6.link)), 0, spannableString.length(), 0);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        View viewFindViewById2 = rootView.findViewById(k6.camera_mediaLinkInfo_title);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById2).setText((linkToAccountModule == null || (camera5 = linkToAccountModule.getCamera()) == null || (mediaLinkInfo = camera5.getMediaLinkInfo()) == null) ? null : mediaLinkInfo.getTitle());
        View viewFindViewById3 = rootView.findViewById(k6.camera_mediadetailinfo_title);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById3).setText((linkToAccountModule == null || (camera4 = linkToAccountModule.getCamera()) == null || (mediaDetailInfo4 = camera4.getMediaDetailInfo()) == null) ? null : mediaDetailInfo4.getTitle());
        View viewFindViewById4 = rootView.findViewById(k6.camera_mediadetailinfo_subtitle);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById4).setText((linkToAccountModule == null || (camera3 = linkToAccountModule.getCamera()) == null || (mediaDetailInfo3 = camera3.getMediaDetailInfo()) == null) ? null : mediaDetailInfo3.getSubtitle());
        String url = (linkToAccountModule == null || (camera2 = linkToAccountModule.getCamera()) == null || (mediaDetailInfo2 = camera2.getMediaDetailInfo()) == null || (media2 = mediaDetailInfo2.getMedia()) == null) ? null : media2.getUrl();
        if (url != null && !StringsKt.isBlank(url)) {
            LinkTabModule camera8 = linkToAccountModule.getCamera();
            AnimatedImageView.d dVarA = t2().a((camera8 == null || (mediaDetailInfo = camera8.getMediaDetailInfo()) == null || (media = mediaDetailInfo.getMedia()) == null) ? null : media.type);
            AnimatedImageView.f fVar = new AnimatedImageView.f();
            if (dVarA == AnimatedImageView.d.LOTTIE) {
                fVar.k();
            }
            AnimatedImageView animatedImageViewFindViewById = rootView.findViewById(k6.camera_mediaLinkInfo_item_img);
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
        view.setOnClickListener(new View.OnClickListener() { // from class: l20.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                m.y2(this.a, linkToAccountModule, view3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y2(m mVar, LinkToAccountModule linkToAccountModule, View view) {
        LinkTabModule camera;
        LinkTabModule.LinkCTA cta;
        String url;
        Intent intent = new Intent(mVar.getContext(), (Class<?>) FtueActivity.class);
        intent.setAction("ftue_start_lob");
        String strB = (linkToAccountModule == null || (camera = linkToAccountModule.getCamera()) == null || (cta = camera.getCta()) == null || (url = cta.getUrl()) == null) ? null : ep.b0.b(url, "feature");
        if (strB == null) {
            strB = "";
        }
        intent.putExtra("feature", strB);
        mVar.startActivityForResult(intent, 198765);
    }

    public String getAnalyticsPageName() {
        return "";
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 198765 && resultCode == -1) {
            u2();
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.linkingViewModel = (b0) v1.d(requireActivity(), getViewModelFactory()).a(b0.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(m6.fragment_linking_hub_camera, container, false);
        HyperionButton hyperionButtonFindViewById = viewInflate.findViewById(k6.btn_use_camera);
        Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById, "findViewById(...)");
        this.btnUseCamera = hyperionButtonFindViewById;
        View viewFindViewById = viewInflate.findViewById(k6.cameraScrollView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.cameraScrollView = (ScrollView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(k6.cameraErrorContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cameraErrorContainer = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(k6.cameraErrorMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.cameraErrorMessage = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(k6.cameraErrorIcon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.cameraErrorIcon = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(k6.cameraErrorIconContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.cameraErrorIconContainer = (LinearLayout) viewFindViewById5;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(k6.media_items_list);
        Intrinsics.checkNotNull(recyclerViewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.mediaLinkInfoItemRecycleView = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaLinkInfoItemRecycleView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        AnimatedImageView animatedImageViewFindViewById = viewInflate.findViewById(k6.camera_mediaLinkInfo_item_img);
        Intrinsics.checkNotNull(animatedImageViewFindViewById, "null cannot be cast to non-null type com.disney.wdpro.support.views.AnimatedImageView");
        AnimatedImageView animatedImageView = animatedImageViewFindViewById;
        animatedImageView.getStaticImageView().setAdjustViewBounds(true);
        animatedImageView.getStaticImageView().getLayoutParams().height = -2;
        return viewInflate;
    }

    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        b0 b0Var = this.linkingViewModel;
        b0 b0Var2 = null;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var = null;
        }
        b0Var.U().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: l20.j
            public final Object invoke(Object obj) {
                return m.v2(this.a, view, (LinkToAccountModule) obj);
            }
        }));
        b0 b0Var3 = this.linkingViewModel;
        if (b0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
        } else {
            b0Var2 = b0Var3;
        }
        b0Var2.S().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: l20.k
            public final Object invoke(Object obj) {
                return m.w2(this.a, (b0.LinkError) obj);
            }
        }));
    }

    public final bp.l s2() {
        bp.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final v80.t t2() {
        v80.t tVar = this.mediaTypeUtil;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mediaTypeUtil");
        return null;
    }
}
