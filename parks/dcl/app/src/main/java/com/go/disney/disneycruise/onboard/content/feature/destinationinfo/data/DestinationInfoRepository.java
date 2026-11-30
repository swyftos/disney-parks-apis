package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.di.DclOnBoardDestinationInfoScope;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.vo.DestinationInfo;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardDestinationInfoScope
public class DestinationInfoRepository {
    private final ContentDatabase contentDatabase;

    @Inject
    public DestinationInfoRepository(ContentDatabase contentDatabase) {
        this.contentDatabase = contentDatabase;
    }

    public LiveData<DestinationInfo> getDestinationInfoLiveData(final String dateStr) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<DestinationInfo> destinationInfoLiveData = this.contentDatabase.destinationInfoDao().getDestinationInfoLiveData(dateStr);
        mediatorLiveData.addSource(destinationInfoLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$getDestinationInfoLiveData$1(mediatorLiveData, destinationInfoLiveData, dateStr, (DestinationInfo) obj);
            }
        });
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDestinationInfoLiveData$1(final MediatorLiveData mediatorLiveData, LiveData liveData, String str, final DestinationInfo destinationInfo) {
        mediatorLiveData.removeSource(liveData);
        final LiveData<List<ArticleItem>> destinationInfoArticlesLiveData = this.contentDatabase.destinationInfoDao().getDestinationInfoArticlesLiveData(str);
        mediatorLiveData.addSource(destinationInfoArticlesLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$getDestinationInfoLiveData$0(mediatorLiveData, destinationInfoArticlesLiveData, destinationInfo, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDestinationInfoLiveData$0(MediatorLiveData mediatorLiveData, LiveData liveData, DestinationInfo destinationInfo, List list) {
        mediatorLiveData.removeSource(liveData);
        if (destinationInfo != null) {
            destinationInfo.setArticles(list);
        }
        sourceAllPortTips(mediatorLiveData, destinationInfo);
    }

    public LiveData<DestinationInfo> getDestinationInfoDayLiveData(final int dayId) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<DestinationInfo> destinationInfoDayLiveData = this.contentDatabase.destinationInfoDao().getDestinationInfoDayLiveData(dayId);
        mediatorLiveData.addSource(destinationInfoDayLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$getDestinationInfoDayLiveData$3(mediatorLiveData, destinationInfoDayLiveData, dayId, (DestinationInfo) obj);
            }
        });
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDestinationInfoDayLiveData$3(final MediatorLiveData mediatorLiveData, LiveData liveData, int i, final DestinationInfo destinationInfo) {
        mediatorLiveData.removeSource(liveData);
        final LiveData<List<ArticleItem>> destinationInfoArticlesDayLiveData = this.contentDatabase.destinationInfoDao().getDestinationInfoArticlesDayLiveData(i);
        mediatorLiveData.addSource(destinationInfoArticlesDayLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$getDestinationInfoDayLiveData$2(mediatorLiveData, destinationInfoArticlesDayLiveData, destinationInfo, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDestinationInfoDayLiveData$2(MediatorLiveData mediatorLiveData, LiveData liveData, DestinationInfo destinationInfo, List list) {
        mediatorLiveData.removeSource(liveData);
        if (destinationInfo != null) {
            destinationInfo.setArticles(list);
        }
        sourceAllPortTips(mediatorLiveData, destinationInfo);
    }

    private void sourceAllPortTips(final MediatorLiveData<DestinationInfo> result, final DestinationInfo destinationInfo) {
        final LiveData<List<ArticleItem>> articlesLiveData = getArticlesLiveData(destinationInfo.getVoyageDay().getId());
        result.addSource(articlesLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DestinationInfoRepository.m4574$r8$lambda$0xdW51P8diPLhCDmkMii8s61xQ(result, articlesLiveData, destinationInfo, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$0xdW51P8diPLhCDmkMii-8s61xQ, reason: not valid java name */
    public static /* synthetic */ void m4574$r8$lambda$0xdW51P8diPLhCDmkMii8s61xQ(MediatorLiveData mediatorLiveData, LiveData liveData, DestinationInfo destinationInfo, List list) {
        mediatorLiveData.removeSource(liveData);
        if (destinationInfo != null) {
            destinationInfo.setSelectedPortTips(list);
        }
        mediatorLiveData.setValue(destinationInfo);
    }

    private LiveData<List<ArticleItem>> getArticlesLiveData(String dayId) {
        return this.contentDatabase.goingAshoreInfoDao().getGoingAshoreInfoLiveData(dayId);
    }
}
