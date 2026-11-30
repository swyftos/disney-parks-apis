package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.section.e;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00020\bj\b\u0012\u0004\u0012\u00020\u0002`\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b\u0013\u0010\u0014R'\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00020\bj\b\u0012\u0004\u0012\u00020\u0002`\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ListSectionRecyclerModel;", "Lcom/disney/wdpro/support/section/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "viewType", "", "title", "subTitle", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "", "items", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Comparator;Ljava/util/List;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubTitle", "setSubTitle", "(Ljava/lang/String;)V", "Ljava/util/Comparator;", "getComparator", "()Ljava/util/Comparator;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ListSectionRecyclerModel extends e<g> {

    @NotNull
    private final Comparator<g> comparator;

    @Nullable
    private String subTitle;

    @NotNull
    private final String title;

    public /* synthetic */ ListSectionRecyclerModel(int i, String str, String str2, Comparator comparator, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : str2, comparator, list);
    }

    @NotNull
    public final Comparator<g> getComparator() {
        return this.comparator;
    }

    @Nullable
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setSubTitle(@Nullable String str) {
        this.subTitle = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListSectionRecyclerModel(int i, @NotNull String str, @Nullable String str2, @NotNull Comparator<g> comparator, @NotNull List<? extends g> list) {
        super(new e.a().p(i).m(list).k(comparator));
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(list, "items");
        this.title = str;
        this.subTitle = str2;
        this.comparator = comparator;
    }
}
