package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.google.common.collect.Lists;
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

/* JADX INFO: compiled from: AvatarEntries.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0015\b\u0016\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u001c\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\r\u001a\u00020\u000eJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/service/model/AvatarEntries;", "", "()V", "avatars", "", "Lcom/disney/wdpro/service/model/Avatar;", "(Ljava/util/List;)V", "entries", C4Replicator.REPLICATOR_OPTION_FILTER, "predicate", "Lkotlin/Function1;", "", "filterByAvatarMedia", "mediaFilter", "", "filterByAvatarMediaAsMap", "", "filterDefaultEmptyAvatars", "getEntries", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAvatarEntries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarEntries.kt\ncom/disney/wdpro/service/model/AvatarEntries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1#2:68\n766#3:69\n857#3,2:70\n766#3:72\n857#3,2:73\n1360#3:75\n1446#3,2:76\n766#3:78\n857#3,2:79\n1549#3:81\n1620#3,3:82\n1448#3,3:85\n*S KotlinDebug\n*F\n+ 1 AvatarEntries.kt\ncom/disney/wdpro/service/model/AvatarEntries\n*L\n36#1:69\n36#1:70,2\n61#1:72\n61#1:73,2\n62#1:75\n62#1:76,2\n64#1:78\n64#1:79,2\n65#1:81\n65#1:82,3\n62#1:85,3\n*E\n"})
public final class AvatarEntries {

    @SerializedName("results")
    private List<Avatar> avatars;
    private List<Avatar> entries;

    public AvatarEntries() {
        this.entries = CollectionsKt.emptyList();
        this.avatars = CollectionsKt.emptyList();
    }

    public AvatarEntries(List<Avatar> list) {
        Intrinsics.checkNotNullParameter(list, "avatars");
        this.entries = CollectionsKt.emptyList();
        CollectionsKt.emptyList();
        this.avatars = list;
    }

    public final List<Avatar> getEntries() {
        List<Avatar> list = this.entries;
        if (list.isEmpty()) {
            list = this.avatars;
        }
        return list;
    }

    private final List<Avatar> filter(Function1<? super Avatar, Boolean> predicate) {
        if (this.avatars.isEmpty() && this.entries.isEmpty()) {
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList()");
            return arrayListNewArrayList;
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

    public final List<Avatar> filterDefaultEmptyAvatars() {
        return filter(new Function1<Avatar, Boolean>() { // from class: com.disney.wdpro.service.model.AvatarEntries.filterDefaultEmptyAvatars.1
            public final Boolean invoke(Avatar avatar) {
                Intrinsics.checkNotNullParameter(avatar, "avatar");
                return Boolean.valueOf(!avatar.isDefault());
            }
        });
    }

    public final List<Avatar> filterByAvatarMedia(final String mediaFilter) {
        Intrinsics.checkNotNullParameter(mediaFilter, "mediaFilter");
        return filter(new Function1<Avatar, Boolean>() { // from class: com.disney.wdpro.service.model.AvatarEntries.filterByAvatarMedia.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Boolean invoke(Avatar avatar) {
                Set<Map.Entry<String, Media>> setEntrySet;
                Map.Entry entry;
                Intrinsics.checkNotNullParameter(avatar, "avatar");
                Map<String, Media> media = avatar.getMedia();
                return Boolean.valueOf(StringsKt.equals$default((media == null || (setEntrySet = media.entrySet()) == null || (entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet)) == null) ? null : (String) entry.getKey(), mediaFilter, false, 2, (Object) null));
            }
        });
    }

    public final Map<String, Avatar> filterByAvatarMediaAsMap(String mediaFilter) {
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
}
