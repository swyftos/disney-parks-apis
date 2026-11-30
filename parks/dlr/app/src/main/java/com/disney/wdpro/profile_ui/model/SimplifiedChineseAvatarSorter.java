package com.disney.wdpro.profile_ui.model;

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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/SimplifiedChineseAvatarSorter;", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "<init>", "()V", "sort", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "avatars", "startsWithChineseCharacter", "", "str", "", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSimplifiedChineseAvatarSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimplifiedChineseAvatarSorter.kt\ncom/disney/wdpro/profile_ui/model/SimplifiedChineseAvatarSorter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n774#2:49\n865#2,2:50\n1869#2,2:52\n1#3:54\n*S KotlinDebug\n*F\n+ 1 SimplifiedChineseAvatarSorter.kt\ncom/disney/wdpro/profile_ui/model/SimplifiedChineseAvatarSorter\n*L\n21#1:49\n21#1:50,2\n21#1:52,2\n*E\n"})
public final class SimplifiedChineseAvatarSorter implements AvatarSorter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final Collator chineseComparator = Collator.getInstance(Locale.SIMPLIFIED_CHINESE);

    @NotNull
    private static final Regex latinAlphabetCharStart = new Regex("[A-Za-z0-9\"“”]+.*");

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/SimplifiedChineseAvatarSorter$Companion;", "", "<init>", "()V", "chineseComparator", "Ljava/text/Collator;", "kotlin.jvm.PlatformType", "latinAlphabetCharStart", "Lkotlin/text/Regex;", "getLatinAlphabetCharStart", "()Lkotlin/text/Regex;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Regex getLatinAlphabetCharStart() {
            return SimplifiedChineseAvatarSorter.latinAlphabetCharStart;
        }

        private Companion() {
        }
    }

    @Inject
    public SimplifiedChineseAvatarSorter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$2(UiAvatar uiAvatar, UiAvatar uiAvatar2) {
        return uiAvatar.getName().compareTo(uiAvatar2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$3(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$4$2(UiAvatar uiAvatar, UiAvatar uiAvatar2) {
        return chineseComparator.compare(uiAvatar.getName(), uiAvatar2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$4$3(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final boolean startsWithChineseCharacter(String str) {
        return !latinAlphabetCharStart.matches(str);
    }

    @Override // com.disney.wdpro.profile_ui.model.AvatarSorter
    @NotNull
    public List<UiAvatar> sort(@NotNull List<UiAvatar> avatars) {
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
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.profile_ui.model.i
            public final Object invoke(Object obj2, Object obj3) {
                return Integer.valueOf(SimplifiedChineseAvatarSorter.sort$lambda$2((UiAvatar) obj2, (UiAvatar) obj3));
            }
        };
        List<UiAvatar> mutableList = CollectionsKt.toMutableList(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.profile_ui.model.j
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return SimplifiedChineseAvatarSorter.sort$lambda$3(function2, obj2, obj3);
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
        final Function2 function3 = new Function2() { // from class: com.disney.wdpro.profile_ui.model.k
            public final Object invoke(Object obj3, Object obj4) {
                return Integer.valueOf(SimplifiedChineseAvatarSorter.sort$lambda$4$2((UiAvatar) obj3, (UiAvatar) obj4));
            }
        };
        mutableList.addAll(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.profile_ui.model.l
            @Override // java.util.Comparator
            public final int compare(Object obj3, Object obj4) {
                return SimplifiedChineseAvatarSorter.sort$lambda$4$3(function3, obj3, obj4);
            }
        }));
        return mutableList;
    }
}
