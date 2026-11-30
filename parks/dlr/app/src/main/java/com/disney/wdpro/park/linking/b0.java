package com.disney.wdpro.park.linking;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001]BD\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\u0014¢\u0006\u0004\b\u001d\u0010\u0017J\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0014¢\u0006\u0004\b\u001f\u0010\u0017J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0014¢\u0006\u0004\b!\u0010\u0017J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\"\u0010\u0017J\u0017\u0010$\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b$\u0010%J#\u0010'\u001a\u00020\u00112\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0018\u00010\u0004¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0018\u00010\u0004¢\u0006\u0004\b)\u0010*J#\u0010/\u001a\u00020\u00112\u0006\u0010,\u001a\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020 0-¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00112\u0006\u00101\u001a\u00020 ¢\u0006\u0004\b2\u00103J3\u00106\u001a\u00020\u00112\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u00101\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010 2\u0006\u00105\u001a\u00020\u001eH\u0002¢\u0006\u0004\b6\u00107JM\u0010;\u001a\u00020\u00112\u0006\u00101\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010 2\f\u00108\u001a\b\u0012\u0004\u0012\u00020 0-2\u0006\u00105\u001a\u00020\u001e2\b\u0010:\u001a\u0004\u0018\u0001092\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b;\u0010<JG\u0010>\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010=\u001a\u0004\u0018\u00010 2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u00101\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010 2\u0006\u00105\u001a\u00020\u001eH\u0002¢\u0006\u0004\b>\u0010?J'\u0010@\u001a\u0004\u0018\u00010\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020 0-2\u0006\u00101\u001a\u00020 H\u0002¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u00020\u00152\f\u00108\u001a\b\u0012\u0004\u0012\u00020 0-H\u0002¢\u0006\u0004\bB\u0010CJ%\u0010F\u001a\u00020\u00152\f\u0010D\u001a\b\u0012\u0004\u0012\u00020 0-2\u0006\u0010E\u001a\u00020 H\u0002¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010HR%\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010IR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010JR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010KR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00180M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00150M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010OR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001e0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR$\u0010R\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010IR\u001e\u0010S\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010OR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001a0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00150M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010OR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020 0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010VR \u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180Z0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Lcom/disney/wdpro/park/linking/b0;", "Landroidx/lifecycle/r1;", "Lyn/i;", "experienceRepository", "", "Ly70/b;", "Ly70/d;", "Lkotlin/jvm/JvmSuppressWildcards;", "validators", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/linking/e0;", "searchEntitlementHandler", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Lyn/i;Ljava/util/Map;Landroid/content/Context;Lcom/disney/wdpro/park/linking/e0;Lkotlinx/coroutines/l0;)V", "", "onCleared", "()V", "Landroidx/lifecycle/m0;", "", "H", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facility/model/LinkToAccountModule;", "K", "Lcom/disney/wdpro/park/linking/b0$a;", "I", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigation", "Ly70/c;", "G", "", "E", "J", "tabType", "S", "(Ly70/c;)V", "data", "R", "(Ljava/util/Map;)V", "F", "()Ljava/util/Map;", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "manualEntry", "", "inputStrings", "N", "(Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;Ljava/util/List;)V", "confirmationNumber", "P", "(Ljava/lang/String;)V", "name", "linkingHubTabType", "C", "(Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;Ljava/lang/String;Ljava/lang/String;Ly70/c;)V", "validatorNames", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ErrorStates;", "errorState", "M", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ly70/c;Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ErrorStates;Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;)V", "message", "D", "(Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ErrorStates;Ljava/lang/String;Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;Ljava/lang/String;Ljava/lang/String;Ly70/c;)V", "L", "(Ljava/util/List;Ljava/lang/String;)Ly70/d;", "T", "(Ljava/util/List;)Z", "regexList", "inputString", "Q", "(Ljava/util/List;Ljava/lang/String;)Z", "Lyn/i;", "Ljava/util/Map;", "Landroid/content/Context;", "Lcom/disney/wdpro/park/linking/e0;", "Lkotlinx/coroutines/l0;", "Landroidx/lifecycle/r0;", "linkModule", "Landroidx/lifecycle/r0;", "displayLoader", "initialTab", "deeplinkExtraData", "navigation", "Lcom/disney/wdpro/commons/livedata/b;", "errorMessage", "Lcom/disney/wdpro/commons/livedata/b;", "guestLinkingResult", "confirmationMessage", "Lcom/disney/wdpro/dash/a;", "Lcom/disney/wdpro/dash/g;", "changeListener", "Lcom/disney/wdpro/dash/a;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkingHubTabViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkingHubTabViewModel.kt\ncom/disney/wdpro/park/linking/LinkingHubTabViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1869#2,2:248\n1869#2,2:250\n1869#2,2:252\n*S KotlinDebug\n*F\n+ 1 LinkingHubTabViewModel.kt\ncom/disney/wdpro/park/linking/LinkingHubTabViewModel\n*L\n205#1:248,2\n218#1:250,2\n228#1:252,2\n*E\n"})
public final class b0 extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<LinkToAccountModule>> changeListener;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<String> confirmationMessage;

    @NotNull
    private final Context context;

    @NotNull
    private final l0 coroutineDispatcher;

    @Nullable
    private Map<String, String> deeplinkExtraData;

    @NotNull
    private final r0<Boolean> displayLoader;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<LinkError> errorMessage;

    @NotNull
    private final yn.i experienceRepository;

    @NotNull
    private final r0<Boolean> guestLinkingResult;

    @NotNull
    private r0<y70.c> initialTab;

    @NotNull
    private final r0<LinkToAccountModule> linkModule;

    @NotNull
    private final r0<NavigationEntry<?>> navigation;

    @NotNull
    private final e0 searchEntitlementHandler;

    @NotNull
    private final Map<y70.b, y70.d> validators;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.linking.LinkingHubTabViewModel$linkConfirmationId$1", f = "LinkingHubTabViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ ManualLinkTabModule.ErrorStates $errorState;
        final /* synthetic */ Map<String, String> $extraData;
        final /* synthetic */ y70.c $linkingHubTabType;
        final /* synthetic */ y70.d $localValidator;
        final /* synthetic */ ManualLinkTabModule.ManualEntry $manualEntry;
        final /* synthetic */ String $name;
        final /* synthetic */ List<String> $validatorNames;
        int label;

        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/park/linking/b0$b$a", "Ly70/e;", "Lcom/disney/wdpro/commons/t;", "Ly70/f;", "result", "", "a", "(Lcom/disney/wdpro/commons/t;)V", "b", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements y70.e {
            final /* synthetic */ String $confirmationNumber;
            final /* synthetic */ ManualLinkTabModule.ErrorStates $errorState;
            final /* synthetic */ y70.a $it;
            final /* synthetic */ y70.c $linkingHubTabType;
            final /* synthetic */ ManualLinkTabModule.ManualEntry $manualEntry;
            final /* synthetic */ String $name;
            final /* synthetic */ b0 this$0;

            a(b0 b0Var, y70.a aVar, ManualLinkTabModule.ErrorStates errorStates, ManualLinkTabModule.ManualEntry manualEntry, String str, String str2, y70.c cVar) {
                this.this$0 = b0Var;
                this.$it = aVar;
                this.$errorState = errorStates;
                this.$manualEntry = manualEntry;
                this.$confirmationNumber = str;
                this.$name = str2;
                this.$linkingHubTabType = cVar;
            }

            public void a(com.disney.wdpro.commons.t<y70.f> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.this$0.displayLoader.postValue(Boolean.FALSE);
                y70.f fVar = (y70.f) result.getPayload();
                if (!fVar.b()) {
                    String strA = fVar.a();
                    if (strA != null) {
                        this.this$0.D(this.$errorState, strA, this.$manualEntry, this.$confirmationNumber, this.$name, this.$linkingHubTabType);
                        return;
                    }
                    return;
                }
                String strA2 = fVar.a();
                if (strA2 != null && strA2.length() != 0) {
                    this.this$0.confirmationMessage.postValue(fVar.a());
                }
                this.this$0.navigation.postValue(this.$it.navigateTo(this.this$0.context));
            }

            public void b() {
                this.this$0.displayLoader.postValue(Boolean.FALSE);
                this.this$0.navigation.postValue(this.$it.navigateToConfirmation(this.this$0.context));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<String> list, String str, y70.c cVar, ManualLinkTabModule.ErrorStates errorStates, ManualLinkTabModule.ManualEntry manualEntry, String str2, y70.d dVar, Map<String, String> map, Continuation<? super b> continuation) {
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
            y70.a validator;
            Entitlement xbandEntitlement;
            String shortRangePublicId;
            Entitlement xbandEntitlement2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (b0.this.T(this.$validatorNames)) {
                ApiResponse apiResponseA = b0.this.searchEntitlementHandler.a(this.$confirmationNumber, this.$linkingHubTabType);
                validator = null;
                if (apiResponseA.getIsSuccess()) {
                    b0.this.guestLinkingResult.postValue(Boxing.boxBoolean(true));
                    List<SearchResult> listB = apiResponseA.b();
                    SearchResult searchResult = listB != null ? (SearchResult) CollectionsKt.firstOrNull(listB) : null;
                    String type = searchResult != null ? searchResult.getType() : null;
                    y70.b bVarA = type != null ? j0.a(type, (searchResult == null || (xbandEntitlement2 = searchResult.getXbandEntitlement()) == null) ? null : xbandEntitlement2.getCategory()) : null;
                    if (bVarA == y70.b.MAGICBAND_VALIDATOR && (xbandEntitlement = searchResult.getXbandEntitlement()) != null && (shortRangePublicId = xbandEntitlement.getShortRangePublicId()) != null) {
                        this.$extraData.put("shortRangePublicId", shortRangePublicId);
                    }
                    y70.d dVar = (y70.d) b0.this.validators.get(bVarA);
                    if (dVar != null) {
                        validator = dVar.getValidator();
                    }
                } else {
                    b0.this.guestLinkingResult.postValue(Boxing.boxBoolean(false));
                    b0.this.D(this.$errorState, apiResponseA.getErrorMessage(), this.$manualEntry, this.$confirmationNumber, this.$name, this.$linkingHubTabType);
                    b0.this.displayLoader.postValue(Boxing.boxBoolean(false));
                }
            } else {
                validator = this.$localValidator.getValidator();
            }
            y70.a aVar = validator;
            if (aVar != null) {
                String str = this.$confirmationNumber;
                Map<String, String> map = this.$extraData;
                String str2 = this.$name;
                y70.c cVar = this.$linkingHubTabType;
                aVar.validateLink(str, map, str2, cVar, new a(b0.this, aVar, this.$errorState, this.$manualEntry, str, str2, cVar));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public b0(@NotNull yn.i iVar, @NotNull Map<y70.b, y70.d> map, @NotNull Context context, @NotNull e0 e0Var, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(iVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(map, "validators");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(e0Var, "searchEntitlementHandler");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        this.experienceRepository = iVar;
        this.validators = map;
        this.context = context;
        this.searchEntitlementHandler = e0Var;
        this.coroutineDispatcher = l0Var;
        this.linkModule = new r0<>();
        this.displayLoader = new r0<>();
        this.initialTab = new r0<>();
        this.navigation = new r0<>();
        this.errorMessage = new com.disney.wdpro.commons.livedata.b<>();
        this.guestLinkingResult = new r0<>();
        this.confirmationMessage = new com.disney.wdpro.commons.livedata.b<>();
        com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<LinkToAccountModule>> aVar = new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.park.linking.a0
            public final void a(Object obj) {
                b0.B(this.a, (com.disney.wdpro.dash.g) obj);
            }
        };
        this.changeListener = aVar;
        com.disney.wdpro.dash.g gVarC = iVar.c();
        if (gVarC != null) {
            gVarC.q1(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(b0 b0Var, com.disney.wdpro.dash.g gVar) {
        LinkToAccountModule linkToAccountModule;
        if (gVar == null || (linkToAccountModule = (LinkToAccountModule) CollectionsKt.firstOrNull(gVar)) == null) {
            return;
        }
        b0Var.linkModule.postValue(linkToAccountModule);
    }

    private final void C(ManualLinkTabModule.ManualEntry manualEntry, String confirmationNumber, String name, y70.c linkingHubTabType) {
        this.errorMessage.postValue(new LinkError("", "", "", "", "", manualEntry, confirmationNumber, name, linkingHubTabType, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(ManualLinkTabModule.ErrorStates errorState, String message, ManualLinkTabModule.ManualEntry manualEntry, String confirmationNumber, String name, y70.c linkingHubTabType) {
        this.errorMessage.postValue(new LinkError(message, errorState != null ? errorState.getTextColor() : null, errorState != null ? errorState.getIcon() : null, errorState != null ? errorState.getIconColor() : null, errorState != null ? errorState.getIconBackground() : null, manualEntry, confirmationNumber, name, linkingHubTabType, false, 512, null));
    }

    private final y70.d L(List<String> validatorNames, String confirmationNumber) {
        Iterator<T> it = validatorNames.iterator();
        while (it.hasNext()) {
            y70.d dVar = this.validators.get(y70.b.Companion.a((String) it.next()));
            if (dVar != null) {
                List<String> listProvideInitialValidationRegex = dVar.provideInitialValidationRegex();
                List<String> list = listProvideInitialValidationRegex;
                if (list == null || list.isEmpty() || Q(listProvideInitialValidationRegex, confirmationNumber)) {
                    return dVar;
                }
            }
        }
        return null;
    }

    private final void M(String confirmationNumber, String name, List<String> validatorNames, y70.c linkingHubTabType, ManualLinkTabModule.ErrorStates errorState, ManualLinkTabModule.ManualEntry manualEntry) {
        this.displayLoader.setValue(Boolean.TRUE);
        y70.d dVarL = L(validatorNames, confirmationNumber);
        if (dVarL != null) {
            kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new b(validatorNames, confirmationNumber, linkingHubTabType, errorState, manualEntry, name, dVarL, new LinkedHashMap(), null), 2, (Object) null);
        } else {
            this.displayLoader.setValue(Boolean.FALSE);
            if (errorState != null) {
                D(errorState, errorState.getText(), manualEntry, confirmationNumber, name, linkingHubTabType);
            }
        }
    }

    private final boolean Q(List<String> regexList, String inputString) {
        Iterator<T> it = regexList.iterator();
        while (it.hasNext()) {
            if (Pattern.compile((String) it.next()).matcher(inputString).matches()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T(List<String> validatorNames) {
        Iterator<T> it = validatorNames.iterator();
        while (it.hasNext()) {
            if (CollectionsKt.contains(g0.INSTANCE.a(), y70.b.Companion.a((String) it.next()))) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final m0<String> E() {
        return this.confirmationMessage;
    }

    @Nullable
    public final Map<String, String> F() {
        return this.deeplinkExtraData;
    }

    @NotNull
    public final m0<y70.c> G() {
        return this.initialTab;
    }

    @NotNull
    public final m0<Boolean> H() {
        return this.displayLoader;
    }

    @NotNull
    public final m0<LinkError> I() {
        return this.errorMessage;
    }

    @NotNull
    public final m0<Boolean> J() {
        return this.guestLinkingResult;
    }

    @NotNull
    public final m0<LinkToAccountModule> K() {
        return this.linkModule;
    }

    public final void N(@NotNull ManualLinkTabModule.ManualEntry manualEntry, @NotNull List<String> inputStrings) {
        Intrinsics.checkNotNullParameter(manualEntry, "manualEntry");
        Intrinsics.checkNotNullParameter(inputStrings, "inputStrings");
        String str = inputStrings.get(0);
        String str2 = inputStrings.size() > 1 ? inputStrings.get(1) : null;
        List textEntries = manualEntry.getTextEntries();
        if (textEntries == null || textEntries.isEmpty()) {
            this.navigation.postValue(new DeepLinkNavigationEntry.b(manualEntry.getCta().getUrl()).k());
            return;
        }
        y70.c cVar = y70.c.MANUAL_ENTRY_VIEW;
        C(manualEntry, str, str2, cVar);
        List<String> clientSpecified = manualEntry.getClientSpecified();
        Intrinsics.checkNotNullExpressionValue(clientSpecified, "getClientSpecified(...)");
        M(str, str2, clientSpecified, cVar, manualEntry.getErrorState(), manualEntry);
    }

    public final void P(@NotNull String confirmationNumber) {
        LinkTabModule camera;
        LinkTabModule.LinkCTA cta;
        List<String> validators;
        LinkTabModule camera2;
        String strB;
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        y70.c cVar = y70.c.CAMERA_VIEW;
        ManualLinkTabModule.ErrorStates errorState = null;
        C(null, confirmationNumber, null, cVar);
        LinkToAccountModule linkToAccountModule = (LinkToAccountModule) this.linkModule.getValue();
        if (linkToAccountModule == null || (camera = linkToAccountModule.getCamera()) == null || (cta = camera.getCta()) == null || (validators = cta.getValidators()) == null) {
            return;
        }
        String str = (!Patterns.WEB_URL.matcher(confirmationNumber).matches() || (strB = com.disney.wdpro.dash.couchbase.z.b(confirmationNumber, "vid")) == null) ? confirmationNumber : strB;
        LinkToAccountModule linkToAccountModule2 = (LinkToAccountModule) this.linkModule.getValue();
        if (linkToAccountModule2 != null && (camera2 = linkToAccountModule2.getCamera()) != null) {
            errorState = camera2.getErrorState();
        }
        M(str, null, validators, cVar, errorState, null);
    }

    public final void R(@Nullable Map<String, String> data) {
        this.deeplinkExtraData = data;
    }

    public final void S(@Nullable y70.c tabType) {
        this.initialTab.setValue(tabType);
    }

    @NotNull
    public final m0<NavigationEntry<?>> getNavigation() {
        return this.navigation;
    }

    protected void onCleared() {
        com.disney.wdpro.dash.g gVarC = this.experienceRepository.c();
        if (gVarC != null) {
            gVarC.j0(this.changeListener);
        }
        super.onCleared();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.linking.b0$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b#\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b$\u0010\u0013R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/park/linking/b0$a;", "", "", "message", "messageColor", "errorIcon", "errorIconColor", "errorIconBackground", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "manualEntry", "confirmationNumber", "name", "Ly70/c;", "linkingHubTabType", "", "displayErrorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;Ljava/lang/String;Ljava/lang/String;Ly70/c;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "i", "c", "e", "d", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "g", "()Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "a", "j", "Ly70/c;", "f", "()Ly70/c;", "Z", "b", "()Z", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LinkError {
        public static final int $stable = 8;

        @NotNull
        private final String confirmationNumber;
        private final boolean displayErrorMessage;

        @Nullable
        private final String errorIcon;

        @Nullable
        private final String errorIconBackground;

        @Nullable
        private final String errorIconColor;

        @NotNull
        private final y70.c linkingHubTabType;

        @Nullable
        private final ManualLinkTabModule.ManualEntry manualEntry;

        @Nullable
        private final String message;

        @Nullable
        private final String messageColor;

        @Nullable
        private final String name;

        public LinkError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable ManualLinkTabModule.ManualEntry manualEntry, @NotNull String str6, @Nullable String str7, @NotNull y70.c cVar, boolean z) {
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

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDisplayErrorMessage() {
            return this.displayErrorMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getErrorIcon() {
            return this.errorIcon;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getErrorIconBackground() {
            return this.errorIconBackground;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getErrorIconColor() {
            return this.errorIconColor;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkError)) {
                return false;
            }
            LinkError linkError = (LinkError) other;
            return Intrinsics.areEqual(this.message, linkError.message) && Intrinsics.areEqual(this.messageColor, linkError.messageColor) && Intrinsics.areEqual(this.errorIcon, linkError.errorIcon) && Intrinsics.areEqual(this.errorIconColor, linkError.errorIconColor) && Intrinsics.areEqual(this.errorIconBackground, linkError.errorIconBackground) && Intrinsics.areEqual(this.manualEntry, linkError.manualEntry) && Intrinsics.areEqual(this.confirmationNumber, linkError.confirmationNumber) && Intrinsics.areEqual(this.name, linkError.name) && this.linkingHubTabType == linkError.linkingHubTabType && this.displayErrorMessage == linkError.displayErrorMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final y70.c getLinkingHubTabType() {
            return this.linkingHubTabType;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final ManualLinkTabModule.ManualEntry getManualEntry() {
            return this.manualEntry;
        }

        @Nullable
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

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getMessageColor() {
            return this.messageColor;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public String toString() {
            return "LinkError(message=" + this.message + ", messageColor=" + this.messageColor + ", errorIcon=" + this.errorIcon + ", errorIconColor=" + this.errorIconColor + ", errorIconBackground=" + this.errorIconBackground + ", manualEntry=" + this.manualEntry + ", confirmationNumber=" + this.confirmationNumber + ", name=" + this.name + ", linkingHubTabType=" + this.linkingHubTabType + ", displayErrorMessage=" + this.displayErrorMessage + ")";
        }

        public /* synthetic */ LinkError(String str, String str2, String str3, String str4, String str5, ManualLinkTabModule.ManualEntry manualEntry, String str6, String str7, y70.c cVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, manualEntry, str6, str7, cVar, (i & 512) != 0 ? true : z);
        }
    }
}
