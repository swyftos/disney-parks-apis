package com.disney.wdpro.facilityui.datasources.fetchers;

import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import co.CategoryItem;
import com.disney.wdpro.facility.model.CategoryListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0010\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/fetchers/h;", "", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityManager", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "<init>", "(Lcom/disney/wdpro/facilityui/manager/n;Lkotlinx/coroutines/l0;)V", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "item", "Lco/b;", "g", "(Lcom/disney/wdpro/facility/model/CategoryListItem;)Lco/b;", "Landroidx/lifecycle/m0;", "", "d", "()Landroidx/lifecycle/m0;", "categoryItem", "f", "(Lco/b;)Lcom/disney/wdpro/facility/model/CategoryListItem;", "Lcom/disney/wdpro/facilityui/manager/n;", "e", "()Lcom/disney/wdpro/facilityui/manager/n;", "Lkotlinx/coroutines/l0;", "getBackgroundDispatcher", "()Lkotlinx/coroutines/l0;", "categoriesList", "Ljava/util/List;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderCategoryFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderCategoryFetcher.kt\ncom/disney/wdpro/facilityui/datasources/fetchers/FinderCategoryFetcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n231#2,2:48\n*S KotlinDebug\n*F\n+ 1 FinderCategoryFetcher.kt\ncom/disney/wdpro/facilityui/datasources/fetchers/FinderCategoryFetcher\n*L\n40#1:48,2\n*E\n"})
public final class h {

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private List<? extends CategoryListItem> categoriesList;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n facilityManager;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/lifecycle/n0;", "", "Lco/b;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.fetchers.FinderCategoryFetcher$fetchCategories$1", f = "FinderCategoryFetcher.kt", i = {0}, l = {35}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nFinderCategoryFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderCategoryFetcher.kt\ncom/disney/wdpro/facilityui/datasources/fetchers/FinderCategoryFetcher$fetchCategories$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n1586#2:48\n1661#2,3:49\n*S KotlinDebug\n*F\n+ 1 FinderCategoryFetcher.kt\ncom/disney/wdpro/facilityui/datasources/fetchers/FinderCategoryFetcher$fetchCategories$1\n*L\n35#1:48\n35#1:49,3\n*E\n"})
    static final class b extends SuspendLambda implements Function2<n0<List<? extends CategoryItem>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<List<CategoryItem>> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = h.this.new b(continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h hVar = h.this;
                List<CategoryListItem> list = hVar.getFacilityManager().y().get();
                Intrinsics.checkNotNullExpressionValue(list, "get(...)");
                hVar.categoriesList = list;
                List list2 = h.this.categoriesList;
                h hVar2 = h.this;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(hVar2.g((CategoryListItem) it.next()));
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (n0Var.emit(arrayList, this) == coroutine_suspended) {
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
    }

    @Inject
    public h(@NotNull com.disney.wdpro.facilityui.manager.n nVar, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(nVar, "facilityManager");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        this.facilityManager = nVar;
        this.backgroundDispatcher = l0Var;
        this.categoriesList = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CategoryItem g(CategoryListItem item) {
        String id;
        String id2 = item.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        String name = item.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String icon = item.getIcon();
        Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
        CategoryListItem.ClientPopulated clientPopulated = item.getClientPopulated();
        if (clientPopulated == null || (id = clientPopulated.getId()) == null) {
            id = "";
        }
        return new CategoryItem(id2, name, icon, id, item.isDefaultCategory(), item.isDefaultDashboardCategory());
    }

    @NotNull
    public final m0<List<CategoryItem>> d() {
        return androidx.lifecycle.i.c(this.backgroundDispatcher, 0L, new b(null), 2, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final com.disney.wdpro.facilityui.manager.n getFacilityManager() {
        return this.facilityManager;
    }

    @NotNull
    public final CategoryListItem f(@NotNull CategoryItem categoryItem) {
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        for (CategoryListItem categoryListItem : this.categoriesList) {
            if (Intrinsics.areEqual(categoryListItem.getId(), categoryItem.getId())) {
                return categoryListItem;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
