package com.disney.wdpro.profile_ui.model;

import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/DefaultAvatarSorter;", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "<init>", "()V", "sort", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "avatars", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultAvatarSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultAvatarSorter.kt\ncom/disney/wdpro/profile_ui/model/DefaultAvatarSorter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n774#2:36\n865#2,2:37\n*S KotlinDebug\n*F\n+ 1 DefaultAvatarSorter.kt\ncom/disney/wdpro/profile_ui/model/DefaultAvatarSorter\n*L\n23#1:36\n23#1:37,2\n*E\n"})
public final class DefaultAvatarSorter implements AvatarSorter {
    private static final Collator stringComparator = Collator.getInstance(Locale.US);

    @Inject
    public DefaultAvatarSorter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$1(UiAvatar uiAvatar, UiAvatar uiAvatar2) {
        if (Intrinsics.areEqual(uiAvatar != null ? uiAvatar.getName() : null, uiAvatar2 != null ? uiAvatar2.getName() : null)) {
            return 0;
        }
        if ((uiAvatar != null ? uiAvatar.getName() : null) == null) {
            return 1;
        }
        if ((uiAvatar2 != null ? uiAvatar2.getName() : null) == null) {
            return -1;
        }
        return stringComparator.compare(uiAvatar.getName(), uiAvatar2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$2(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @Override // com.disney.wdpro.profile_ui.model.AvatarSorter
    @NotNull
    public List<UiAvatar> sort(@NotNull List<UiAvatar> avatars) {
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        ArrayList arrayList = new ArrayList();
        for (Object obj : avatars) {
            String name = ((UiAvatar) obj).getName();
            if (name == null || !StringsKt.contains$default(name, "Default", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.profile_ui.model.d
            public final Object invoke(Object obj2, Object obj3) {
                return Integer.valueOf(DefaultAvatarSorter.sort$lambda$1((UiAvatar) obj2, (UiAvatar) obj3));
            }
        };
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.profile_ui.model.e
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return DefaultAvatarSorter.sort$lambda$2(function2, obj2, obj3);
            }
        });
    }
}
