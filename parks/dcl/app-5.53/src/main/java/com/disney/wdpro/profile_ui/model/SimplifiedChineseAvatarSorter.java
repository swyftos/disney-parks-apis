package com.disney.wdpro.profile_ui.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SimplifiedChineseAvatarSorter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/SimplifiedChineseAvatarSorter;", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "()V", "sort", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "avatars", "startsWithChineseCharacter", "", "str", "", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSimplifiedChineseAvatarSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimplifiedChineseAvatarSorter.kt\ncom/disney/wdpro/profile_ui/model/SimplifiedChineseAvatarSorter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n766#2:49\n857#2,2:50\n1855#2,2:52\n1#3:54\n*S KotlinDebug\n*F\n+ 1 SimplifiedChineseAvatarSorter.kt\ncom/disney/wdpro/profile_ui/model/SimplifiedChineseAvatarSorter\n*L\n21#1:49\n21#1:50,2\n21#1:52,2\n*E\n"})
public final class SimplifiedChineseAvatarSorter implements AvatarSorter {
    private static final Collator chineseComparator = Collator.getInstance(Locale.SIMPLIFIED_CHINESE);
    private static final Regex latinAlphabetCharStart = new Regex("[A-Za-z0-9\"“”]+.*");

    @Inject
    public SimplifiedChineseAvatarSorter() {
    }

    @Override // com.disney.wdpro.profile_ui.model.AvatarSorter
    public List<UiAvatar> sort(List<UiAvatar> avatars) {
        Object obj;
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<UiAvatar> list = avatars;
        ArrayList<UiAvatar> arrayList3 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!StringsKt.contains$default(((UiAvatar) next).getId(), "Default", false, 2, (Object) null)) {
                arrayList3.add(next);
            }
        }
        for (UiAvatar uiAvatar : arrayList3) {
            if (startsWithChineseCharacter(uiAvatar.getName())) {
                arrayList.add(uiAvatar);
            } else {
                arrayList2.add(uiAvatar);
            }
        }
        final AnonymousClass3 anonymousClass3 = new Function2<UiAvatar, UiAvatar, Integer>() { // from class: com.disney.wdpro.profile_ui.model.SimplifiedChineseAvatarSorter.sort.3
            public final Integer invoke(UiAvatar uiAvatar2, UiAvatar uiAvatar3) {
                return Integer.valueOf(uiAvatar2.getName().compareTo(uiAvatar3.getName()));
            }
        };
        List<UiAvatar> mutableList = CollectionsKt.toMutableList(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.profile_ui.model.SimplifiedChineseAvatarSorter$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return SimplifiedChineseAvatarSorter.sort$lambda$2(anonymousClass3, obj2, obj3);
            }
        }));
        for (Object obj2 : list) {
            if (StringsKt.contains$default(((UiAvatar) obj2).getId(), "Default", false, 2, (Object) null)) {
                obj = obj2;
                break;
            }
        }
        UiAvatar uiAvatar2 = (UiAvatar) obj;
        if (uiAvatar2 != null) {
            mutableList.add(0, uiAvatar2);
        }
        final SimplifiedChineseAvatarSorter$sort$4$3 simplifiedChineseAvatarSorter$sort$4$3 = new Function2<UiAvatar, UiAvatar, Integer>() { // from class: com.disney.wdpro.profile_ui.model.SimplifiedChineseAvatarSorter$sort$4$3
            public final Integer invoke(UiAvatar uiAvatar3, UiAvatar uiAvatar4) {
                return Integer.valueOf(SimplifiedChineseAvatarSorter.chineseComparator.compare(uiAvatar3.getName(), uiAvatar4.getName()));
            }
        };
        mutableList.addAll(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.profile_ui.model.SimplifiedChineseAvatarSorter$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj3, Object obj4) {
                return SimplifiedChineseAvatarSorter.sort$lambda$6$lambda$5(simplifiedChineseAvatarSorter$sort$4$3, obj3, obj4);
            }
        }));
        return mutableList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$2(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$6$lambda$5(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final boolean startsWithChineseCharacter(String str) {
        return !latinAlphabetCharStart.matches(str);
    }
}
