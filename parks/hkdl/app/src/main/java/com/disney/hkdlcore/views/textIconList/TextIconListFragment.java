package com.disney.hkdlcore.views.textIconList;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.navigation.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.constants.AutomationID;
import com.disney.hkdlcore.databinding.TextIconListFragmentBinding;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.viewmodels.TextIconListViewModel;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.textInstruction.TextInstructionRoute;
import com.disney.hkdluilib.view.textbutton.TextIconButtonDisplayModel;
import com.google.common.reflect.f;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.i;
import ln0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u000bR\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/hkdlcore/views/textIconList/TextIconListFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/hkdlcore/databinding/TextIconListFragmentBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/hkdlcore/databinding/TextIconListFragmentBinding;", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Lcom/disney/hkdlcore/databinding/TextIconListFragmentBinding;)V", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", "Lcom/disney/hkdlcore/views/textIconList/TextIconListFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/hkdlcore/views/textIconList/TextIconListFragmentArgs;", "args", "Lcom/disney/hkdlcore/viewmodels/TextIconListViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/hkdlcore/viewmodels/TextIconListViewModel;", "viewModel", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nTextIconListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextIconListFragment.kt\ncom/disney/hkdlcore/views/textIconList/TextIconListFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n42#2,3:124\n1#3:127\n*S KotlinDebug\n*F\n+ 1 TextIconListFragment.kt\ncom/disney/hkdlcore/views/textIconList/TextIconListFragment\n*L\n39#1:124,3\n*E\n"})
public final class TextIconListFragment extends HKDLBaseFragment<TextIconListFragmentBinding> {

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(TextIconListFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.hkdlcore.views.textIconList.TextIconListFragment$special$$inlined$navArgs$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m341invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.views.textIconList.c
        public final Object invoke() {
            return TextIconListFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b0\u0007¨\u0006\t"}, d2 = {"Lcom/disney/hkdlcore/views/textIconList/TextIconListFragment$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getTitleContentArgValue", C4Constants.LogDomain.DEFAULT, "list", C4Constants.LogDomain.DEFAULT, "Lkotlin/Triple;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTitleContentArgValue(List<Triple<String, String, String>> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            String json = GsonInstrumentation.toJson(new Gson(), list);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.views.textIconList.TextIconListFragment$onViewCreated$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.views.textIconList.TextIconListFragment$onViewCreated$4", f = "TextIconListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextIconAdapter $textIconAdapter;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlcore.views.textIconList.TextIconListFragment$onViewCreated$4$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlcore.views.textIconList.TextIconListFragment$onViewCreated$4$1", f = "TextIconListFragment.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ TextIconAdapter $textIconAdapter;
            int label;
            final /* synthetic */ TextIconListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(TextIconListFragment textIconListFragment, TextIconAdapter textIconAdapter, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = textIconListFragment;
                this.$textIconAdapter = textIconAdapter;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$textIconAdapter, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<List<Triple<String, String, String>>> textIconList = this.this$0.getViewModel().getTextIconList();
                    final TextIconAdapter textIconAdapter = this.$textIconAdapter;
                    final TextIconListFragment textIconListFragment = this.this$0;
                    j jVar = new j() { // from class: com.disney.hkdlcore.views.textIconList.TextIconListFragment.onViewCreated.4.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<Triple<String, String, String>>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(List<Triple<String, String, String>> list, Continuation<? super Unit> continuation) {
                            TextIconAdapter textIconAdapter2 = textIconAdapter;
                            List<Triple<String, String, String>> list2 = list;
                            TextIconListFragment textIconListFragment2 = textIconListFragment;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            int i2 = 0;
                            for (T t : list2) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Triple triple = (Triple) t;
                                String str = (String) triple.component2();
                                Drawable drawableOrNull = ViewKt.getDrawableOrNull(textIconListFragment2.getContext(), R.drawable.next);
                                int i4 = R.dimen.font_size_16;
                                int i5 = j70.c.hyperion_slate_900;
                                arrayList.add(new TextIconButtonDisplayModel((String) null, ViewKt.applyValue(AutomationID.GENERAL_CON_TNC_PRODUCTS_BTN_PRODUCT_NUM_OF_PRODUCT, MapsKt.mapOf(TuplesKt.to("{# of product}", String.valueOf(i2)))), 0, str, (Drawable) null, 0, 0, i4, R.font.twdc_font_heavy, i5, drawableOrNull, 0, 0, 0, 14453, (DefaultConstructorMarker) null));
                                i2 = i3;
                            }
                            textIconAdapter2.setTextIconList(arrayList);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (textIconList.collect(jVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.hkdlcore.views.textIconList.TextIconListFragment$onViewCreated$4$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlcore.views.textIconList.TextIconListFragment$onViewCreated$4$2", f = "TextIconListFragment.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TextIconListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(TextIconListFragment textIconListFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = textIconListFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    i<Triple<String, String, String>> onClickTextIconEvent = this.this$0.getViewModel().getOnClickTextIconEvent();
                    final TextIconListFragment textIconListFragment = this.this$0;
                    j jVar = new j() { // from class: com.disney.hkdlcore.views.textIconList.TextIconListFragment.onViewCreated.4.2.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Triple<String, String, String>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(Triple<String, String, String> triple, Continuation<? super Unit> continuation) {
                            String str = (String) triple.component1();
                            new TextIconListFragmentRouter().route(androidx.navigation.fragment.c.a(textIconListFragment), new TextInstructionRoute(str, (String) triple.component3(), textIconListFragment.getArgs().getMaintenanceDomain()));
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (onClickTextIconEvent.collect(jVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(TextIconAdapter textIconAdapter, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$textIconAdapter = textIconAdapter;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = TextIconListFragment.this.new AnonymousClass4(this.$textIconAdapter, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass1(TextIconListFragment.this, this.$textIconAdapter, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(TextIconListFragment.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextIconListFragmentArgs getArgs() {
        return (TextIconListFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextIconListViewModel getViewModel() {
        return (TextIconListViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(TextIconListFragment textIconListFragment, int i) {
        textIconListFragment.getViewModel().onClick(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextIconListViewModel viewModel_delegate$lambda$0(TextIconListFragment textIconListFragment) {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, textIconListFragment.requireActivity().getApplication());
        return (TextIconListViewModel) TextIconListViewModel.INSTANCE.getFactory().create(TextIconListViewModel.class, dVar);
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public MaintenanceDomain maintenanceDomainIfRequired() {
        Object obj;
        String maintenanceDomain = getArgs().getMaintenanceDomain();
        if (maintenanceDomain == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(MaintenanceDomain.valueOf(maintenanceDomain));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (MaintenanceDomain) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment, com.disney.hkdlcore.views.maintenance.IMaintenance
    public String maintenanceTitle() {
        String title = getArgs().getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        return title;
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public TextIconListFragmentBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        TextIconListFragmentBinding textIconListFragmentBindingInflate = TextIconListFragmentBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(textIconListFragmentBindingInflate, "inflate(...)");
        return textIconListFragmentBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(TextIconListFragmentBinding textIconListFragmentBinding) {
        Intrinsics.checkNotNullParameter(textIconListFragmentBinding, "<this>");
        RecyclerView recyclerView = textIconListFragmentBinding.recyclerView;
        recyclerView.setContentDescription(AutomationID.GENERAL_CON_TNC_PRODUCTS.getValue());
        recyclerView.setImportantForAccessibility(1);
        HKDLToolbar hKDLToolbar = textIconListFragmentBinding.toolBar;
        String title = getArgs().getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        hKDLToolbar.setNavbarType(new NavbarType.Back(title, false, null, 6, null));
        FrameLayout root = hKDLToolbar.getBinding().getRoot();
        root.setImportantForAccessibility(1);
        root.setContentDescription(AutomationID.GENERAL_CON_HEADER.getValue());
        hKDLToolbar.getBinding().toolbarIconLeft.setContentDescription(AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue());
        TextView textView = hKDLToolbar.getBinding().toolbarTitle;
        hKDLToolbar.getBinding().toolbarTitle.setContentDescription(AutomationID.GENERAL_CON_HEADER_LBL_TITLE.getValue());
        textView.setImportantForAccessibility(1);
        TextIconAdapter textIconAdapter = new TextIconAdapter(new Function1() { // from class: com.disney.hkdlcore.views.textIconList.b
            public final Object invoke(Object obj) {
                return TextIconListFragment.onViewCreated$lambda$2(this.a, ((Integer) obj).intValue());
            }
        });
        RecyclerView recyclerView2 = textIconListFragmentBinding.recyclerView;
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        recyclerView2.setAdapter(textIconAdapter);
        Intrinsics.checkNotNull(recyclerView2);
        ViewKt.replaceItemDecorations(recyclerView2, new androidx.recyclerview.widget.i(recyclerView2.getContext(), 1));
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass4(textIconAdapter, null), 3, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            Object objFromJson = GsonInstrumentation.fromJson(new Gson(), getArgs().getListOfTripleTitleNameContent(), new f<List<? extends Triple<? extends String, ? extends String, ? extends String>>>() { // from class: com.disney.hkdlcore.views.textIconList.TextIconListFragment$onViewCreated$5$listType$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            getViewModel().updateList((List) objFromJson);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
