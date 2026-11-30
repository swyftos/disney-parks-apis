package com.disney.wdpro.locationservices.location_regions.data.repositories.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\bJ\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0006\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository;", "I", "O", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "request", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository$FetchOperation;", "input", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FetchOperation", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BaseRepository<I, O> {
    @Nullable
    Object request(I i, @NotNull Continuation<? super FetchOperation<O>> continuation);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002B:\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0002H\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR5\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository$FetchOperation;", "O", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlinx/coroutines/l0;", "dispatcher", "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "fetchBody", "<init>", "(Lkotlinx/coroutines/l0;Lkotlin/jvm/functions/Function2;)V", "fetch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/l0;", "Lkotlin/jvm/functions/Function2;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchOperation<O> {

        @NotNull
        private final l0 dispatcher;

        @NotNull
        private final Function2<p0, Continuation<? super O>, Object> fetchBody;

        public FetchOperation(@NotNull l0 l0Var, @NotNull Function2<? super p0, ? super Continuation<? super O>, ? extends Object> function2) {
            Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
            Intrinsics.checkNotNullParameter(function2, "fetchBody");
            this.dispatcher = l0Var;
            this.fetchBody = function2;
        }

        @Nullable
        public final Object fetch(@NotNull Continuation<? super O> continuation) {
            return i.g(this.dispatcher, (Function2) new PropertyReference0Impl(this) { // from class: com.disney.wdpro.locationservices.location_regions.data.repositories.common.BaseRepository$FetchOperation$fetch$2
                public Object get() {
                    return ((BaseRepository.FetchOperation) ((CallableReference) this).receiver).fetchBody;
                }
            }.get(), continuation);
        }

        public /* synthetic */ FetchOperation(l0 l0Var, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? g1.b() : l0Var, function2);
        }
    }
}
