package com.disney.wdpro.photopasslib.lal.common.presentation.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.lal.common.presentation.ui.adapter.EducationalModalAdapter;
import com.disney.wdpro.photopasslib.lal.common.presentation.ui.models.LalEducationalContent;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u0011\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010-R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/EducationalModal;", "Landroidx/fragment/app/l;", "<init>", "()V", "", "setUpListeners", "sendCloseAnalytics", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Landroid/widget/ImageView;", "btnClose", "Landroid/widget/ImageView;", "Landroidx/recyclerview/widget/RecyclerView;", "contentRecycler", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationalModalAdapter;", "contentAdapter", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationalModalAdapter;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/models/LalEducationalContent;", "contentList", "Ljava/util/List;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class EducationalModal extends l implements TraceFieldInterface {

    @NotNull
    public static final String CONTENT_LIST = "content_list";
    public Trace _nr_trace;

    @Inject
    public k analyticsHelper;
    private ImageView btnClose;
    private ConstraintLayout container;
    private EducationalModalAdapter contentAdapter;

    @NotNull
    private List<LalEducationalContent> contentList = CollectionsKt.emptyList();
    private RecyclerView contentRecycler;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/EducationalModal$Companion;", "", "<init>", "()V", "CONTENT_LIST", "", "createInstance", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/EducationalModal;", "contentList", "", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/models/LalEducationalContent;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EducationalModal createInstance(@NotNull List<LalEducationalContent> contentList) {
            Intrinsics.checkNotNullParameter(contentList, "contentList");
            EducationalModal educationalModal = new EducationalModal();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(EducationalModal.CONTENT_LIST, new ArrayList<>(contentList));
            educationalModal.setArguments(bundle);
            return educationalModal;
        }

        private Companion() {
        }
    }

    private final void sendCloseAnalytics() {
        getAnalyticsHelper().l(new m.a("MoreInformationClose").c("link.category", AnalyticsTrackActions.PHOTOPASS_AR_PLUS).d());
    }

    private final void setUpListeners() {
        ImageView imageView = this.btnClose;
        View view = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.lal.common.presentation.ui.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        View view2 = this.container;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            view = view2;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.lal.common.presentation.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.dismiss();
            }
        });
    }

    @NotNull
    public final k getAnalyticsHelper() {
        k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("EducationalModal");
        try {
            TraceMachine.enterMethod(this._nr_trace, "EducationalModal#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "EducationalModal#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        setStyle(1, R.style.LalWhiteModal);
        TraceMachine.exitMethod();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ArrayList parcelableArrayList = arguments.getParcelableArrayList(CONTENT_LIST);
            Intrinsics.checkNotNull(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<com.disney.wdpro.photopasslib.lal.common.presentation.ui.models.LalEducationalContent>");
            this.contentList = parcelableArrayList;
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            window2.setStatusBarColor(dialogOnCreateDialog.getContext().getColor(R.color.midnight_blue));
        }
        return dialogOnCreateDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "EducationalModal#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "EducationalModal#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.lal_educational_modal, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        sendCloseAnalytics();
        super.onDismiss(dialog);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R.id.btn_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.btnClose = (ImageView) viewFindViewById;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.content_recycler);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.contentRecycler = recyclerViewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.lal_educational_modal_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.container = constraintLayoutFindViewById;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.lal_educational_modal);
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.width = (int) (((double) linearLayout.getResources().getDisplayMetrics().widthPixels) * 0.8d);
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setClickable(true);
        }
        this.contentAdapter = new EducationalModalAdapter(this.contentList);
        RecyclerView recyclerView = this.contentRecycler;
        EducationalModalAdapter educationalModalAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRecycler");
            recyclerView = null;
        }
        EducationalModalAdapter educationalModalAdapter2 = this.contentAdapter;
        if (educationalModalAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        } else {
            educationalModalAdapter = educationalModalAdapter2;
        }
        recyclerView.setAdapter(educationalModalAdapter);
        setUpListeners();
    }

    public final void setAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }
}
