package com.disney.wdpro.recommender.core.viewmodels;

import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.core.model.RecommenderPeekViewSubMenuInputArguments;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/recommender/core/model/RecommenderPeekViewSubMenuInputArguments;", "recommenderPeekViewSubMenuInputArguments", "", "setPeekViewSubMenuInputArguments", "(Lcom/disney/wdpro/recommender/core/model/RecommenderPeekViewSubMenuInputArguments;)V", "getPeekViewSubMenuInputArguments", "()Lcom/disney/wdpro/recommender/core/model/RecommenderPeekViewSubMenuInputArguments;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/core/model/RecommenderPeekViewSubMenuInputArguments;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderSubMenuSharedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderSubMenuSharedViewModel.kt\ncom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n774#2:39\n865#2,2:40\n*S KotlinDebug\n*F\n+ 1 RecommenderSubMenuSharedViewModel.kt\ncom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel\n*L\n23#1:39\n23#1:40,2\n*E\n"})
public final class RecommenderSubMenuSharedViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Nullable
    private RecommenderPeekViewSubMenuInputArguments recommenderPeekViewSubMenuInputArguments;

    @Inject
    public RecommenderSubMenuSharedViewModel(@NotNull DateTimeUtils dateTimeUtils, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.dateTimeUtils = dateTimeUtils;
        this.crashHelper = oVar;
    }

    @Nullable
    /* JADX INFO: renamed from: getPeekViewSubMenuInputArguments, reason: from getter */
    public final RecommenderPeekViewSubMenuInputArguments getRecommenderPeekViewSubMenuInputArguments() {
        return this.recommenderPeekViewSubMenuInputArguments;
    }

    public final void setPeekViewSubMenuInputArguments(@NotNull RecommenderPeekViewSubMenuInputArguments recommenderPeekViewSubMenuInputArguments) {
        List<SubMenuType> submenuTypes;
        Intrinsics.checkNotNullParameter(recommenderPeekViewSubMenuInputArguments, "recommenderPeekViewSubMenuInputArguments");
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        UIRecommenderItem item = recommenderPeekViewSubMenuInputArguments.getItem();
        ArrayList arrayList = null;
        if (dateTimeUtils.isFutureDay(item != null ? item.getStartDate() : null, this.crashHelper)) {
            UIRecommenderItem item2 = recommenderPeekViewSubMenuInputArguments.getItem();
            if (item2 != null && (submenuTypes = item2.getSubmenuTypes()) != null) {
                arrayList = new ArrayList();
                for (Object obj : submenuTypes) {
                    if (((SubMenuType) obj) != SubMenuType.GET_DIRECTIONS) {
                        arrayList.add(obj);
                    }
                }
            }
            UIRecommenderItem item3 = recommenderPeekViewSubMenuInputArguments.getItem();
            if (item3 != null) {
                item3.updateSubmenuTypes(arrayList);
            }
            recommenderPeekViewSubMenuInputArguments = RecommenderPeekViewSubMenuInputArguments.copy$default(recommenderPeekViewSubMenuInputArguments, 0, item3, null, null, null, null, 61, null);
        }
        this.recommenderPeekViewSubMenuInputArguments = recommenderPeekViewSubMenuInputArguments;
    }
}
