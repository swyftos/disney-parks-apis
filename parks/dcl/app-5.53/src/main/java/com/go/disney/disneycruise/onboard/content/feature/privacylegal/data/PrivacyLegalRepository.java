package com.go.disney.disneycruise.onboard.content.feature.privacylegal.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PrivacyLegalRepository {
    private static final String CHILDREN_PRIVACY_TITLE = "Children’s Online Privacy Policy";
    private static final String DO_NOT_SELF_MY_INFO_TITLE = "Your Privacy Choices";
    private static final String PRIVACY_POLICY_TITLE = "Privacy Policy";
    private static final String TERMS_OF_USE_TITLE = "Terms of Use";
    private static final String YOUR_US_STATE_PRIVACY_RIGHTS_TITLE = "Your US State Privacy Rights";
    private RemoteConfig remoteConfig;

    public PrivacyLegalRepository(RemoteConfig remoteConfig) {
        this.remoteConfig = remoteConfig;
    }

    public LiveData<List<ArticleItem>> getArticlesLiveData() {
        ArrayList arrayListNewArrayList;
        ArticleItem articleItem = new ArticleItem();
        articleItem.setTitle(TERMS_OF_USE_TITLE);
        articleItem.setContents(this.remoteConfig.getTermsOfUseUrl());
        ArticleItem articleItem2 = new ArticleItem();
        articleItem2.setTitle(PRIVACY_POLICY_TITLE);
        articleItem2.setContents(this.remoteConfig.getPrivacyPolicyUrl());
        ArticleItem articleItem3 = new ArticleItem();
        articleItem3.setTitle(YOUR_US_STATE_PRIVACY_RIGHTS_TITLE);
        articleItem3.setContents(this.remoteConfig.getYourUSPrivacyRightsUrl());
        ArticleItem articleItem4 = new ArticleItem();
        articleItem4.setTitle(CHILDREN_PRIVACY_TITLE);
        articleItem4.setContents(this.remoteConfig.getChildrenOnlinePrivacyPolicyUrl());
        if (this.remoteConfig.isDoNotSellMyInfoEnabled()) {
            ArticleItem articleItem5 = new ArticleItem();
            articleItem5.setTitle(DO_NOT_SELF_MY_INFO_TITLE);
            articleItem5.setContents(this.remoteConfig.getDoNotSellMyPersonalInformationUrl());
            articleItem5.setOneTrust(this.remoteConfig.isDoNotSellMyPersonalInformation());
            arrayListNewArrayList = Lists.newArrayList(new ArticleItem[]{articleItem, articleItem2, articleItem5, articleItem3, articleItem4});
        } else {
            arrayListNewArrayList = Lists.newArrayList(new ArticleItem[]{articleItem, articleItem2, articleItem3, articleItem4});
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(arrayListNewArrayList);
        return mutableLiveData;
    }

    public LiveData<Boolean> isDoNotSellMyPersonalInformation() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Boolean.valueOf(this.remoteConfig.isDoNotSellMyPersonalInformation()));
        return mutableLiveData;
    }
}
