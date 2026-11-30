package com.disney.wdpro.ma.orion.compose.ui.review.preview;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.r1;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.s;
import com.coroutines.InMobileRootLogCallback;
import com.disney.wdpro.ma.orion.compose.ui.review.PartyGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.ui.R;
import d0.q1;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import x3.d;
import x3.h;
import x3.r;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\f\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0012\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "displayedText", "sanitizeForDisplay", "(Ljava/lang/String;)Ljava/lang/String;", "", "isWordInTextLarge", "(Ljava/lang/String;)Z", "Landroidx/compose/ui/e;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/preview/MinimumHeightState;", "state", "Lx3/d;", "density", "minimumHeightModifier", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/review/preview/MinimumHeightState;Lx3/d;)Landroidx/compose/ui/e;", "Landroidx/compose/foundation/lazy/LazyListState;", "Lkotlinx/coroutines/p0;", "scope", "", "disableScrolling", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlinx/coroutines/p0;)V", "", "Lcom/disney/wdpro/ma/orion/compose/ui/review/PartyGuestModel;", "getPartyGuestModel", "()Ljava/util/List;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nYourPartySelectionDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YourPartySelectionDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/preview/YourPartySelectionDataProviderKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,112:1\n1563#2:113\n1634#2,3:114\n1573#2:117\n1604#2,4:118\n59#3:122\n90#4:123\n113#5:124\n*S KotlinDebug\n*F\n+ 1 YourPartySelectionDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/preview/YourPartySelectionDataProviderKt\n*L\n56#1:113\n56#1:114,3\n100#1:117\n100#1:118,4\n66#1:122\n66#1:123\n70#1:124\n*E\n"})
public final class YourPartySelectionDataProviderKt {

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.compose.ui.review.preview.YourPartySelectionDataProviderKt$disableScrolling$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.compose.ui.review.preview.YourPartySelectionDataProviderKt$disableScrolling$1", f = "YourPartySelectionDataProvider.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LazyListState $this_disableScrolling;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.compose.ui.review.preview.YourPartySelectionDataProviderKt$disableScrolling$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/q1;", "", "<anonymous>", "(Ld0/q1;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.ma.orion.compose.ui.review.preview.YourPartySelectionDataProviderKt$disableScrolling$1$1", f = "YourPartySelectionDataProvider.kt", i = {}, l = {InMobileRootLogCallback.f2904420442}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00031 extends SuspendLambda implements Function2<q1, Continuation<? super Unit>, Object> {
            int label;

            C00031(Continuation<? super C00031> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00031(continuation);
            }

            public final Object invoke(q1 q1Var, Continuation<? super Unit> continuation) {
                return create(q1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (z0.a(this) == coroutine_suspended) {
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
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LazyListState lazyListState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_disableScrolling = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_disableScrolling, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LazyListState lazyListState = this.$this_disableScrolling;
                r1 r1Var = r1.PreventUserInput;
                C00031 c00031 = new C00031(null);
                this.label = 1;
                if (lazyListState.scroll(r1Var, c00031, this) == coroutine_suspended) {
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

    public static final void disableScrolling(@NotNull LazyListState lazyListState, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(lazyListState, "<this>");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass1(lazyListState, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<PartyGuestModel> getPartyGuestModel() {
        Set of = SetsKt.setOf(new Pair[]{new Pair("Hubert Blaine Wolfeschlegelsteinhausenbergerdorff Sr", "This Guest has reached the maximum number of times allowed to enjoy this experience with Disney Genie+ service."), new Pair("Spectacular Cause", "This Guest has reached the maximum number of times allowed to enjoy this experience with Disney Genie+ service."), new Pair("Jason Maderski", "This Guest has reached the maximum number of times allowed to enjoy this experience with Disney Genie+ service."), new Pair("Chris Buruchian", "This Guest has reached the maximum number of times allowed to enjoy this experience with Disney Genie+ service."), new Pair("Todd Smith", "This Guest has reached the maximum number of times allowed to enjoy this experience with Disney Genie+ service."), new Pair("Julio Catano", "This Guest has reached the maximum number of times allowed to enjoy this experience with Disney Genie+ service.")});
        int size = of.size();
        Set set = of;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        int i = 0;
        for (Object obj : set) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            arrayList.add(new PartyGuestModel(new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR), (String) pair.getFirst(), (String) pair.getSecond(), pair.getFirst() + " " + i2 + " of " + size));
            i = i2;
        }
        return arrayList;
    }

    public static final boolean isWordInTextLarge(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "displayedText");
        List<String> listSplit = new Regex("\\s+").split(StringsKt.trim(str).toString(), 0);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit, 10));
        for (String str2 : listSplit) {
            if (str2.length() > 0 && str2.length() > 14) {
                return true;
            }
            arrayList.add(Unit.INSTANCE);
        }
        return false;
    }

    @NotNull
    public static final e minimumHeightModifier(@NotNull e eVar, @NotNull final MinimumHeightState minimumHeightState, @NotNull final d dVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(minimumHeightState, "state");
        Intrinsics.checkNotNullParameter(dVar, "density");
        e eVarA = s.a(eVar, new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.preview.b
            public final Object invoke(Object obj) {
                return YourPartySelectionDataProviderKt.minimumHeightModifier$lambda$0(dVar, minimumHeightState, (r) obj);
            }
        });
        h hVarM341getMinHeightlTKBWiU = minimumHeightState.m341getMinHeightlTKBWiU();
        return i3.b(eVarA, 0.0f, hVarM341getMinHeightlTKBWiU != null ? hVarM341getMinHeightlTKBWiU.o() : h.b.c(), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit minimumHeightModifier$lambda$0(d dVar, MinimumHeightState minimumHeightState, r rVar) {
        float fV0 = dVar.v0((int) (rVar.j() & 4294967295L));
        h hVarM341getMinHeightlTKBWiU = minimumHeightState.m341getMinHeightlTKBWiU();
        if (h.g(fV0, hVarM341getMinHeightlTKBWiU != null ? hVarM341getMinHeightlTKBWiU.o() : h.h(0)) > 0) {
            minimumHeightState.m342setMinHeightYLDhkOg(h.e(fV0));
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public static final String sanitizeForDisplay(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "displayedText");
        return new Regex("\\s").replace(str, "\n");
    }
}
