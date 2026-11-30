package l20;

import android.content.Context;
import android.util.Patterns;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.LinkTabModule;
import com.disney.wdpro.facility.model.LinkToAccountModule;
import com.disney.wdpro.facility.model.ManualLinkTabModule;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001]BD\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\u0014¢\u0006\u0004\b\u001d\u0010\u0017J\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0014¢\u0006\u0004\b\u001f\u0010\u0017J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0014¢\u0006\u0004\b!\u0010\u0017J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\"\u0010\u0017J\u0017\u0010$\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b$\u0010%J#\u0010'\u001a\u00020\u00112\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0018\u00010\u0004¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0018\u00010\u0004¢\u0006\u0004\b)\u0010*J#\u0010/\u001a\u00020\u00112\u0006\u0010,\u001a\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020 0-¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00112\u0006\u00101\u001a\u00020 ¢\u0006\u0004\b2\u00103J3\u00106\u001a\u00020\u00112\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u00101\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010 2\u0006\u00105\u001a\u00020\u001eH\u0002¢\u0006\u0004\b6\u00107JM\u0010;\u001a\u00020\u00112\u0006\u00101\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010 2\f\u00108\u001a\b\u0012\u0004\u0012\u00020 0-2\u0006\u00105\u001a\u00020\u001e2\b\u0010:\u001a\u0004\u0018\u0001092\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b;\u0010<JG\u0010>\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010=\u001a\u0004\u0018\u00010 2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u00101\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010 2\u0006\u00105\u001a\u00020\u001eH\u0002¢\u0006\u0004\b>\u0010?J'\u0010@\u001a\u0004\u0018\u00010\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020 0-2\u0006\u00101\u001a\u00020 H\u0002¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u00020\u00152\f\u00108\u001a\b\u0012\u0004\u0012\u00020 0-H\u0002¢\u0006\u0004\bB\u0010CJ%\u0010F\u001a\u00020\u00152\f\u0010D\u001a\b\u0012\u0004\u0012\u00020 0-2\u0006\u0010E\u001a\u00020 H\u0002¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010HR%\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010IR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010JR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010KR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00180M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00150M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010OR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001e0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR$\u0010R\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010IR\u001e\u0010S\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010OR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001a0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00150M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010OR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020 0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010VR \u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180Z0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Ll20/b0;", "Landroidx/lifecycle/r1;", "Ljs/j;", "experienceRepository", "", "Ln80/b;", "Ln80/d;", "Lkotlin/jvm/JvmSuppressWildcards;", "validators", "Landroid/content/Context;", "context", "Ll20/e0;", "searchEntitlementHandler", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Ljs/j;Ljava/util/Map;Landroid/content/Context;Ll20/e0;Lkotlinx/coroutines/l0;)V", "", "onCleared", "()V", "Landroidx/lifecycle/m0;", "", "R", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facility/model/LinkToAccountModule;", "U", "Ll20/b0$a;", "S", "Lcom/disney/wdpro/aligator/NavigationEntry;", "W", "Ln80/c;", "Q", "", "O", "T", "tabType", "c0", "(Ln80/c;)V", "data", "b0", "(Ljava/util/Map;)V", "P", "()Ljava/util/Map;", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "manualEntry", "", "inputStrings", "Y", "(Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;Ljava/util/List;)V", "confirmationNumber", "Z", "(Ljava/lang/String;)V", "name", "linkingHubTabType", "M", "(Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;Ljava/lang/String;Ljava/lang/String;Ln80/c;)V", "validatorNames", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ErrorStates;", "errorState", "X", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ln80/c;Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ErrorStates;Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;)V", "message", "N", "(Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ErrorStates;Ljava/lang/String;Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;Ljava/lang/String;Ljava/lang/String;Ln80/c;)V", "V", "(Ljava/util/List;Ljava/lang/String;)Ln80/d;", "d0", "(Ljava/util/List;)Z", "regexList", "inputString", "a0", "(Ljava/util/List;Ljava/lang/String;)Z", "Ljs/j;", "Ljava/util/Map;", "Landroid/content/Context;", "Ll20/e0;", "Lkotlinx/coroutines/l0;", "Landroidx/lifecycle/r0;", "linkModule", "Landroidx/lifecycle/r0;", "displayLoader", "initialTab", "deeplinkExtraData", "navigation", "Lto/b;", "errorMessage", "Lto/b;", "guestLinkingResult", "confirmationMessage", "Ldp/a;", "Ldp/g;", "changeListener", "Ldp/a;", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkingHubTabViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkingHubTabViewModel.kt\ncom/disney/wdpro/park/linking/LinkingHubTabViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1869#2,2:248\n1869#2,2:250\n1869#2,2:252\n*S KotlinDebug\n*F\n+ 1 LinkingHubTabViewModel.kt\ncom/disney/wdpro/park/linking/LinkingHubTabViewModel\n*L\n205#1:248,2\n218#1:250,2\n228#1:252,2\n*E\n"})
public final class b0 extends r1 {
    private final dp.a<dp.g<LinkToAccountModule>> changeListener;
    private final to.b<String> confirmationMessage;
    private final Context context;
    private final l0 coroutineDispatcher;
    private Map<String, String> deeplinkExtraData;
    private final r0<Boolean> displayLoader;
    private final to.b<LinkError> errorMessage;
    private final js.j experienceRepository;
    private final r0<Boolean> guestLinkingResult;
    private r0<n80.c> initialTab;
    private final r0<LinkToAccountModule> linkModule;
    private final r0<NavigationEntry<?>> navigation;
    private final e0 searchEntitlementHandler;
    private final Map<n80.b, n80.d> validators;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.linking.LinkingHubTabViewModel$linkConfirmationId$1", f = "LinkingHubTabViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ ManualLinkTabModule.ErrorStates $errorState;
        final /* synthetic */ Map<String, String> $extraData;
        final /* synthetic */ n80.c $linkingHubTabType;
        final /* synthetic */ n80.d $localValidator;
        final /* synthetic */ ManualLinkTabModule.ManualEntry $manualEntry;
        final /* synthetic */ String $name;
        final /* synthetic */ List<String> $validatorNames;
        int label;

        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"l20/b0$b$a", "Ln80/e;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class a implements n80.e {
            final /* synthetic */ String $confirmationNumber;
            final /* synthetic */ ManualLinkTabModule.ErrorStates $errorState;
            final /* synthetic */ n80.a $it;
            final /* synthetic */ n80.c $linkingHubTabType;
            final /* synthetic */ ManualLinkTabModule.ManualEntry $manualEntry;
            final /* synthetic */ String $name;
            final /* synthetic */ b0 this$0;

            a(b0 b0Var, n80.a aVar, ManualLinkTabModule.ErrorStates errorStates, ManualLinkTabModule.ManualEntry manualEntry, String str, String str2, n80.c cVar) {
                this.this$0 = b0Var;
                this.$it = aVar;
                this.$errorState = errorStates;
                this.$manualEntry = manualEntry;
                this.$confirmationNumber = str;
                this.$name = str2;
                this.$linkingHubTabType = cVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<String> list, String str, n80.c cVar, ManualLinkTabModule.ErrorStates errorStates, ManualLinkTabModule.ManualEntry manualEntry, String str2, n80.d dVar, Map<String, String> map, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$validatorNames = list;
            this.$confirmationNumber = str;
            this.$linkingHubTabType = cVar;
            this.$errorState = errorStates;
            this.$manualEntry = manualEntry;
            this.$name = str2;
            this.$localValidator = dVar;
            this.$extraData = map;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b0.this.new b(this.$validatorNames, this.$confirmationNumber, this.$linkingHubTabType, this.$errorState, this.$manualEntry, this.$name, this.$localValidator, this.$extraData, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            n80.a aVarB;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (b0.this.d0(this.$validatorNames)) {
                ApiResponse apiResponseA = b0.this.searchEntitlementHandler.a(this.$confirmationNumber, this.$linkingHubTabType);
                aVarB = null;
                if (apiResponseA.getIsSuccess()) {
                    b0.this.guestLinkingResult.postValue(Boxing.boxBoolean(true));
                    List<SearchResult> listB = apiResponseA.b();
                    SearchResult searchResult = listB != null ? (SearchResult) CollectionsKt.firstOrNull(listB) : null;
                    String type = searchResult != null ? searchResult.getType() : null;
                    if (searchResult != null) {
                        searchResult.b();
                    }
                    n80.b bVarA = type != null ? j0.a(type, null) : null;
                    if (bVarA == n80.b.MAGICBAND_VALIDATOR) {
                        searchResult.b();
                    }
                    n80.d dVar = (n80.d) b0.this.validators.get(bVarA);
                    if (dVar != null) {
                        aVarB = dVar.b();
                    }
                } else {
                    b0.this.guestLinkingResult.postValue(Boxing.boxBoolean(false));
                    b0.this.N(this.$errorState, apiResponseA.getErrorMessage(), this.$manualEntry, this.$confirmationNumber, this.$name, this.$linkingHubTabType);
                    b0.this.displayLoader.postValue(Boxing.boxBoolean(false));
                }
            } else {
                aVarB = this.$localValidator.b();
            }
            n80.a aVar = aVarB;
            if (aVar != null) {
                String str = this.$confirmationNumber;
                Map<String, String> map = this.$extraData;
                String str2 = this.$name;
                n80.c cVar = this.$linkingHubTabType;
                aVar.a(str, map, str2, cVar, new a(b0.this, aVar, this.$errorState, this.$manualEntry, str, str2, cVar));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public b0(js.j jVar, Map<n80.b, n80.d> map, Context context, e0 e0Var, @Named("ioDispatcher") l0 l0Var) {
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(map, "validators");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(e0Var, "searchEntitlementHandler");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        this.experienceRepository = jVar;
        this.validators = map;
        this.context = context;
        this.searchEntitlementHandler = e0Var;
        this.coroutineDispatcher = l0Var;
        this.linkModule = new r0<>();
        this.displayLoader = new r0<>();
        this.initialTab = new r0<>();
        this.navigation = new r0<>();
        this.errorMessage = new to.b<>();
        this.guestLinkingResult = new r0<>();
        this.confirmationMessage = new to.b<>();
        dp.a<dp.g<LinkToAccountModule>> aVar = new dp.a() { // from class: l20.a0
            public final void a(Object obj) {
                b0.L(this.a, (dp.g) obj);
            }
        };
        this.changeListener = aVar;
        dp.g gVarC = jVar.c();
        if (gVarC != null) {
            gVarC.V(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(b0 b0Var, dp.g gVar) {
        LinkToAccountModule linkToAccountModule;
        if (gVar == null || (linkToAccountModule = (LinkToAccountModule) CollectionsKt.firstOrNull(gVar)) == null) {
            return;
        }
        b0Var.linkModule.postValue(linkToAccountModule);
    }

    private final void M(ManualLinkTabModule.ManualEntry manualEntry, String confirmationNumber, String name, n80.c linkingHubTabType) {
        this.errorMessage.postValue(new LinkError("", "", "", "", "", manualEntry, confirmationNumber, name, linkingHubTabType, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(ManualLinkTabModule.ErrorStates errorState, String message, ManualLinkTabModule.ManualEntry manualEntry, String confirmationNumber, String name, n80.c linkingHubTabType) {
        this.errorMessage.postValue(new LinkError(message, errorState != null ? errorState.getTextColor() : null, errorState != null ? errorState.getIcon() : null, errorState != null ? errorState.getIconColor() : null, errorState != null ? errorState.getIconBackground() : null, manualEntry, confirmationNumber, name, linkingHubTabType, false, 512, null));
    }

    private final n80.d V(List<String> validatorNames, String confirmationNumber) {
        Iterator<T> it = validatorNames.iterator();
        while (it.hasNext()) {
            n80.d dVar = this.validators.get(n80.b.Companion.a((String) it.next()));
            if (dVar != null) {
                List<String> listA = dVar.a();
                List<String> list = listA;
                if (list == null || list.isEmpty() || a0(listA, confirmationNumber)) {
                    return dVar;
                }
            }
        }
        return null;
    }

    private final void X(String confirmationNumber, String name, List<String> validatorNames, n80.c linkingHubTabType, ManualLinkTabModule.ErrorStates errorState, ManualLinkTabModule.ManualEntry manualEntry) {
        this.displayLoader.setValue(Boolean.TRUE);
        n80.d dVarV = V(validatorNames, confirmationNumber);
        if (dVarV != null) {
            kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new b(validatorNames, confirmationNumber, linkingHubTabType, errorState, manualEntry, name, dVarV, new LinkedHashMap(), null), 2, (Object) null);
        } else {
            this.displayLoader.setValue(Boolean.FALSE);
            if (errorState != null) {
                N(errorState, errorState.getText(), manualEntry, confirmationNumber, name, linkingHubTabType);
            }
        }
    }

    private final boolean a0(List<String> regexList, String inputString) {
        Iterator<T> it = regexList.iterator();
        while (it.hasNext()) {
            if (Pattern.compile((String) it.next()).matcher(inputString).matches()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d0(List<String> validatorNames) {
        Iterator<T> it = validatorNames.iterator();
        while (it.hasNext()) {
            if (CollectionsKt.contains(g0.INSTANCE.a(), n80.b.Companion.a((String) it.next()))) {
                return false;
            }
        }
        return true;
    }

    public final m0<String> O() {
        return this.confirmationMessage;
    }

    public final Map<String, String> P() {
        return this.deeplinkExtraData;
    }

    public final m0<n80.c> Q() {
        return this.initialTab;
    }

    public final m0<Boolean> R() {
        return this.displayLoader;
    }

    public final m0<LinkError> S() {
        return this.errorMessage;
    }

    public final m0<Boolean> T() {
        return this.guestLinkingResult;
    }

    public final m0<LinkToAccountModule> U() {
        return this.linkModule;
    }

    public final m0<NavigationEntry<?>> W() {
        return this.navigation;
    }

    public final void Y(ManualLinkTabModule.ManualEntry manualEntry, List<String> inputStrings) {
        Intrinsics.checkNotNullParameter(manualEntry, "manualEntry");
        Intrinsics.checkNotNullParameter(inputStrings, "inputStrings");
        String str = inputStrings.get(0);
        String str2 = inputStrings.size() > 1 ? inputStrings.get(1) : null;
        List textEntries = manualEntry.getTextEntries();
        if (textEntries == null || textEntries.isEmpty()) {
            this.navigation.postValue(new DeepLinkNavigationEntry.b(manualEntry.getCta().getUrl()).k());
            return;
        }
        n80.c cVar = n80.c.MANUAL_ENTRY_VIEW;
        M(manualEntry, str, str2, cVar);
        List<String> clientSpecified = manualEntry.getClientSpecified();
        Intrinsics.checkNotNullExpressionValue(clientSpecified, "getClientSpecified(...)");
        X(str, str2, clientSpecified, cVar, manualEntry.getErrorState(), manualEntry);
    }

    public final void Z(String confirmationNumber) {
        LinkTabModule camera;
        LinkTabModule.LinkCTA cta;
        List<String> validators;
        LinkTabModule camera2;
        String strB;
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        n80.c cVar = n80.c.CAMERA_VIEW;
        ManualLinkTabModule.ErrorStates errorState = null;
        M(null, confirmationNumber, null, cVar);
        LinkToAccountModule linkToAccountModule = (LinkToAccountModule) this.linkModule.getValue();
        if (linkToAccountModule == null || (camera = linkToAccountModule.getCamera()) == null || (cta = camera.getCta()) == null || (validators = cta.getValidators()) == null) {
            return;
        }
        String str = (!Patterns.WEB_URL.matcher(confirmationNumber).matches() || (strB = ep.b0.b(confirmationNumber, "vid")) == null) ? confirmationNumber : strB;
        LinkToAccountModule linkToAccountModule2 = (LinkToAccountModule) this.linkModule.getValue();
        if (linkToAccountModule2 != null && (camera2 = linkToAccountModule2.getCamera()) != null) {
            errorState = camera2.getErrorState();
        }
        X(str, null, validators, cVar, errorState, null);
    }

    public final void b0(Map<String, String> data) {
        this.deeplinkExtraData = data;
    }

    public final void c0(n80.c tabType) {
        this.initialTab.setValue(tabType);
    }

    protected void onCleared() {
        dp.g gVarC = this.experienceRepository.c();
        if (gVarC != null) {
            gVarC.y(this.changeListener);
        }
        super.onCleared();
    }

    /* JADX INFO: renamed from: l20.b0$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b#\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b$\u0010\u0013R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Ll20/b0$a;", "", "", "message", "messageColor", "errorIcon", "errorIconColor", "errorIconBackground", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "manualEntry", "confirmationNumber", "name", "Ln80/c;", "linkingHubTabType", "", "displayErrorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;Ljava/lang/String;Ljava/lang/String;Ln80/c;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "i", "c", "e", "d", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "g", "()Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "a", "j", "Ln80/c;", "f", "()Ln80/c;", "Z", "b", "()Z", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LinkError {
        private final String confirmationNumber;
        private final boolean displayErrorMessage;
        private final String errorIcon;
        private final String errorIconBackground;
        private final String errorIconColor;
        private final n80.c linkingHubTabType;
        private final ManualLinkTabModule.ManualEntry manualEntry;
        private final String message;
        private final String messageColor;
        private final String name;

        public LinkError(String str, String str2, String str3, String str4, String str5, ManualLinkTabModule.ManualEntry manualEntry, String str6, String str7, n80.c cVar, boolean z) {
            Intrinsics.checkNotNullParameter(str6, "confirmationNumber");
            Intrinsics.checkNotNullParameter(cVar, "linkingHubTabType");
            this.message = str;
            this.messageColor = str2;
            this.errorIcon = str3;
            this.errorIconColor = str4;
            this.errorIconBackground = str5;
            this.manualEntry = manualEntry;
            this.confirmationNumber = str6;
            this.name = str7;
            this.linkingHubTabType = cVar;
            this.displayErrorMessage = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDisplayErrorMessage() {
            return this.displayErrorMessage;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getErrorIcon() {
            return this.errorIcon;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getErrorIconBackground() {
            return this.errorIconBackground;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getErrorIconColor() {
            return this.errorIconColor;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkError)) {
                return false;
            }
            LinkError linkError = (LinkError) other;
            return Intrinsics.areEqual(this.message, linkError.message) && Intrinsics.areEqual(this.messageColor, linkError.messageColor) && Intrinsics.areEqual(this.errorIcon, linkError.errorIcon) && Intrinsics.areEqual(this.errorIconColor, linkError.errorIconColor) && Intrinsics.areEqual(this.errorIconBackground, linkError.errorIconBackground) && Intrinsics.areEqual(this.manualEntry, linkError.manualEntry) && Intrinsics.areEqual(this.confirmationNumber, linkError.confirmationNumber) && Intrinsics.areEqual(this.name, linkError.name) && this.linkingHubTabType == linkError.linkingHubTabType && this.displayErrorMessage == linkError.displayErrorMessage;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final n80.c getLinkingHubTabType() {
            return this.linkingHubTabType;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final ManualLinkTabModule.ManualEntry getManualEntry() {
            return this.manualEntry;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.message;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.messageColor;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.errorIcon;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.errorIconColor;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.errorIconBackground;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            ManualLinkTabModule.ManualEntry manualEntry = this.manualEntry;
            int iHashCode6 = (((iHashCode5 + (manualEntry == null ? 0 : manualEntry.hashCode())) * 31) + this.confirmationNumber.hashCode()) * 31;
            String str6 = this.name;
            return ((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.linkingHubTabType.hashCode()) * 31) + Boolean.hashCode(this.displayErrorMessage);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getMessageColor() {
            return this.messageColor;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public String toString() {
            return "LinkError(message=" + this.message + ", messageColor=" + this.messageColor + ", errorIcon=" + this.errorIcon + ", errorIconColor=" + this.errorIconColor + ", errorIconBackground=" + this.errorIconBackground + ", manualEntry=" + this.manualEntry + ", confirmationNumber=" + this.confirmationNumber + ", name=" + this.name + ", linkingHubTabType=" + this.linkingHubTabType + ", displayErrorMessage=" + this.displayErrorMessage + ")";
        }

        public /* synthetic */ LinkError(String str, String str2, String str3, String str4, String str5, ManualLinkTabModule.ManualEntry manualEntry, String str6, String str7, n80.c cVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, manualEntry, str6, str7, cVar, (i & 512) != 0 ? true : z);
        }
    }
}
