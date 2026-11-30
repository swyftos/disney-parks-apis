package com.disney.wdpro.profile_ui.model;

import android.text.Html;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.utils.AvatarUtils;
import com.disney.wdpro.service.model.Media;
import com.disney.wdpro.service.model.avatar.AvatarIdentifier;
import com.disney.wdpro.service.model.avatar.CategorizedAvatarServiceResponse;
import com.disney.wdpro.service.model.avatar.CharacterAvatar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a$\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005*\b\u0012\u0004\u0012\u00020\b0\u00012\u0006\u0010\t\u001a\u00020\u0006\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\f¨\u0006\r"}, d2 = {"toAvatarTaxonomyList", "", "Lcom/disney/wdpro/profile_ui/model/AvatarTaxonomy;", "Lcom/disney/wdpro/service/model/avatar/CategorizedAvatarServiceResponse;", "findMedia", "", "", "Lcom/disney/wdpro/service/model/Media;", "Lcom/disney/wdpro/service/model/avatar/CharacterAvatar;", "id", "toUiAvatar", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "Lcom/disney/wdpro/profile_ui/model/Character;", "profile-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mappers.kt\ncom/disney/wdpro/profile_ui/model/MappersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n1563#2:61\n1634#2,2:62\n1563#2:64\n1634#2,3:65\n1636#2:68\n*S KotlinDebug\n*F\n+ 1 Mappers.kt\ncom/disney/wdpro/profile_ui/model/MappersKt\n*L\n15#1:61\n15#1:62,2\n19#1:64\n19#1:65,3\n15#1:68\n*E\n"})
public final class MappersKt {
    @NotNull
    public static final Map<String, Media> findMedia(@NotNull List<CharacterAvatar> list, @NotNull String str) {
        Object next;
        Map<String, Media> media;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CharacterAvatar) next).getId(), str));
        CharacterAvatar characterAvatar = (CharacterAvatar) next;
        return (characterAvatar == null || (media = characterAvatar.getMedia()) == null) ? MapsKt.emptyMap() : media;
    }

    @NotNull
    public static final List<AvatarTaxonomy> toAvatarTaxonomyList(@NotNull CategorizedAvatarServiceResponse categorizedAvatarServiceResponse) {
        Intrinsics.checkNotNullParameter(categorizedAvatarServiceResponse, "<this>");
        List<com.disney.wdpro.service.model.avatar.AvatarTaxonomy> taxonomies = categorizedAvatarServiceResponse.getTaxonomies();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(taxonomies, 10));
        for (com.disney.wdpro.service.model.avatar.AvatarTaxonomy avatarTaxonomy : taxonomies) {
            String id = avatarTaxonomy.getId();
            String string = Html.fromHtml(avatarTaxonomy.getName(), 63).toString();
            List<AvatarIdentifier> characterAvatars = avatarTaxonomy.getCharacterAvatars();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(characterAvatars, 10));
            for (AvatarIdentifier avatarIdentifier : characterAvatars) {
                arrayList2.add(new Character(avatarIdentifier.getId(), Html.fromHtml(avatarIdentifier.getName(), 63).toString(), findMedia(categorizedAvatarServiceResponse.getCharacterAvatars(), avatarIdentifier.getId()), false, 8, null));
            }
            arrayList.add(new AvatarTaxonomy(id, string, arrayList2));
        }
        return arrayList;
    }

    @NotNull
    public static final UiAvatar toUiAvatar(@NotNull Character character) {
        Intrinsics.checkNotNullParameter(character, "<this>");
        return new UiAvatar(AvatarUtils.splitAvatarId(character.getId()), character.getName(), character.getMedia());
    }
}
