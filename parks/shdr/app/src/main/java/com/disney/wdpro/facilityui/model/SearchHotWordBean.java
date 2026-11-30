package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/model/SearchHotWordBean;", "Ljava/io/Serializable;", "category", "", "searchBarWords", "word", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCategory", "()Ljava/lang/String;", "getSearchBarWords", "getWord", "()Ljava/util/List;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SearchHotWordBean implements Serializable {
    private final String category;
    private final String searchBarWords;
    private final List<String> word;

    public SearchHotWordBean(String category, String searchBarWords, List<String> word) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(searchBarWords, "searchBarWords");
        Intrinsics.checkNotNullParameter(word, "word");
        this.category = category;
        this.searchBarWords = searchBarWords;
        this.word = word;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchHotWordBean copy$default(SearchHotWordBean searchHotWordBean, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchHotWordBean.category;
        }
        if ((i & 2) != 0) {
            str2 = searchHotWordBean.searchBarWords;
        }
        if ((i & 4) != 0) {
            list = searchHotWordBean.word;
        }
        return searchHotWordBean.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchBarWords() {
        return this.searchBarWords;
    }

    public final List<String> component3() {
        return this.word;
    }

    public final SearchHotWordBean copy(String category, String searchBarWords, List<String> word) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(searchBarWords, "searchBarWords");
        Intrinsics.checkNotNullParameter(word, "word");
        return new SearchHotWordBean(category, searchBarWords, word);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchHotWordBean)) {
            return false;
        }
        SearchHotWordBean searchHotWordBean = (SearchHotWordBean) other;
        return Intrinsics.areEqual(this.category, searchHotWordBean.category) && Intrinsics.areEqual(this.searchBarWords, searchHotWordBean.searchBarWords) && Intrinsics.areEqual(this.word, searchHotWordBean.word);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getSearchBarWords() {
        return this.searchBarWords;
    }

    public final List<String> getWord() {
        return this.word;
    }

    public int hashCode() {
        return (((this.category.hashCode() * 31) + this.searchBarWords.hashCode()) * 31) + this.word.hashCode();
    }

    public String toString() {
        return "SearchHotWordBean(category=" + this.category + ", searchBarWords=" + this.searchBarWords + ", word=" + this.word + ")";
    }
}
