package com.disney.wdpro.service.model;

import com.disney.wdpro.service.business.APIConstants;
import com.google.common.collect.n1;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0002\u0010\u0007J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fH\u0002J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u001c\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/service/model/AvatarEntries;", "", "<init>", "()V", "avatars", "", "Lcom/disney/wdpro/service/model/Avatar;", "(Ljava/util/List;)V", APIConstants.JsonKeys.ENTRIES, "getEntries", "filter", "predicate", "Lkotlin/Function1;", "", "filterDefaultEmptyAvatars", "filterByAvatarMedia", "mediaFilter", "", "filterByAvatarMediaAsMap", "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvatarEntries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarEntries.kt\ncom/disney/wdpro/service/model/AvatarEntries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1#2:68\n774#3:69\n865#3,2:70\n774#3:72\n865#3,2:73\n1374#3:75\n1460#3,2:76\n774#3:78\n865#3,2:79\n1563#3:81\n1634#3,3:82\n1462#3,3:85\n*S KotlinDebug\n*F\n+ 1 AvatarEntries.kt\ncom/disney/wdpro/service/model/AvatarEntries\n*L\n36#1:69\n36#1:70,2\n61#1:72\n61#1:73,2\n62#1:75\n62#1:76,2\n64#1:78\n64#1:79,2\n65#1:81\n65#1:82,3\n62#1:85,3\n*E\n"})
public final class AvatarEntries {

    @SerializedName("results")
    @NotNull
    private List<Avatar> avatars;

    @NotNull
    private List<Avatar> entries;

    public AvatarEntries() {
        this.entries = CollectionsKt.emptyList();
        this.avatars = CollectionsKt.emptyList();
    }

    private final List<Avatar> filter(Function1<? super Avatar, Boolean> predicate) {
        if (this.avatars.isEmpty() && this.entries.isEmpty()) {
            ArrayList arrayListI = n1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            return arrayListI;
        }
        if (!this.entries.isEmpty()) {
            this.avatars = this.entries;
        }
        List<Avatar> list = this.avatars;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filterByAvatarMedia$lambda$0(String str, Avatar avatar) {
        Set<Map.Entry<String, Media>> setEntrySet;
        Map.Entry entry;
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Map<String, Media> media = avatar.getMedia();
        return StringsKt.equals$default((media == null || (setEntrySet = media.entrySet()) == null || (entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet)) == null) ? null : (String) entry.getKey(), str, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filterDefaultEmptyAvatars$lambda$0(Avatar avatar) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        return !avatar.isDefault();
    }

    @NotNull
    public final List<Avatar> filterByAvatarMedia(@NotNull final String mediaFilter) {
        Intrinsics.checkNotNullParameter(mediaFilter, "mediaFilter");
        return filter(new Function1() { // from class: com.disney.wdpro.service.model.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AvatarEntries.filterByAvatarMedia$lambda$0(mediaFilter, (Avatar) obj));
            }
        });
    }

    @NotNull
    public final Map<String, Avatar> filterByAvatarMediaAsMap(@NotNull String mediaFilter) {
        Collection collectionEmptyList;
        Set<Map.Entry<String, Media>> setEntrySet;
        Intrinsics.checkNotNullParameter(mediaFilter, "mediaFilter");
        List<Avatar> list = this.avatars;
        ArrayList<Avatar> arrayList = new ArrayList();
        for (Object obj : list) {
            Map<String, Media> media = ((Avatar) obj).getMedia();
            if (!(media == null || media.isEmpty())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Avatar avatar : arrayList) {
            Map<String, Media> media2 = avatar.getMedia();
            if (media2 == null || (setEntrySet = media2.entrySet()) == null) {
                collectionEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList<Map.Entry> arrayList3 = new ArrayList();
                for (Object obj2 : setEntrySet) {
                    if (Intrinsics.areEqual(((Map.Entry) obj2).getKey(), mediaFilter)) {
                        arrayList3.add(obj2);
                    }
                }
                collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                for (Map.Entry entry : arrayList3) {
                    collectionEmptyList.add(TuplesKt.to(avatar.getId(), avatar));
                }
            }
            CollectionsKt.addAll(arrayList2, collectionEmptyList);
        }
        return MapsKt.toMap(CollectionsKt.distinct(arrayList2));
    }

    @NotNull
    public final List<Avatar> filterDefaultEmptyAvatars() {
        return filter(new Function1() { // from class: com.disney.wdpro.service.model.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AvatarEntries.filterDefaultEmptyAvatars$lambda$0((Avatar) obj));
            }
        });
    }

    @NotNull
    public final List<Avatar> getEntries() {
        List<Avatar> list = this.entries;
        if (list.isEmpty()) {
            list = this.avatars;
        }
        return list;
    }

    public AvatarEntries(@NotNull List<Avatar> list) {
        Intrinsics.checkNotNullParameter(list, "avatars");
        this.entries = CollectionsKt.emptyList();
        CollectionsKt.emptyList();
        this.avatars = list;
    }
}
