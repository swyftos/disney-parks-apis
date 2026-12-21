package com.disney.wdpro.profile_ui.model;

import com.couchbase.lite.internal.core.C4Constants;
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

/* JADX INFO: compiled from: DefaultAvatarSorter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/DefaultAvatarSorter;", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "()V", "sort", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "avatars", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDefaultAvatarSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultAvatarSorter.kt\ncom/disney/wdpro/profile_ui/model/DefaultAvatarSorter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n766#2:36\n857#2,2:37\n*S KotlinDebug\n*F\n+ 1 DefaultAvatarSorter.kt\ncom/disney/wdpro/profile_ui/model/DefaultAvatarSorter\n*L\n23#1:36\n23#1:37,2\n*E\n"})
public final class DefaultAvatarSorter implements AvatarSorter {
    private static final Collator stringComparator = Collator.getInstance(Locale.US);

    @Inject
    public DefaultAvatarSorter() {
    }

    @Override // com.disney.wdpro.profile_ui.model.AvatarSorter
    public List<UiAvatar> sort(List<UiAvatar> avatars) {
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        ArrayList arrayList = new ArrayList();
        for (Object obj : avatars) {
            String name = ((UiAvatar) obj).getName();
            if (name == null || !StringsKt.contains$default(name, "Default", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        final AnonymousClass2 anonymousClass2 = new Function2<UiAvatar, UiAvatar, Integer>() { // from class: com.disney.wdpro.profile_ui.model.DefaultAvatarSorter.sort.2
            public final Integer invoke(UiAvatar uiAvatar, UiAvatar uiAvatar2) {
                if (Intrinsics.areEqual(uiAvatar != null ? uiAvatar.getName() : null, uiAvatar2 != null ? uiAvatar2.getName() : null)) {
                    return 0;
                }
                if ((uiAvatar != null ? uiAvatar.getName() : null) == null) {
                    return 1;
                }
                if ((uiAvatar2 != null ? uiAvatar2.getName() : null) == null) {
                    return -1;
                }
                return Integer.valueOf(DefaultAvatarSorter.stringComparator.compare(uiAvatar.getName(), uiAvatar2.getName()));
            }
        };
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.profile_ui.model.DefaultAvatarSorter$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return DefaultAvatarSorter.sort$lambda$1(anonymousClass2, obj2, obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$1(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }
}
