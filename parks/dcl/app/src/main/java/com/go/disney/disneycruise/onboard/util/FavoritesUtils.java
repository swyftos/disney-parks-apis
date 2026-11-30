package com.go.disney.disneycruise.onboard.util;

import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.onboard.data.favorites.model.Favorite;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FavoriteUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/util/FavoritesUtils;", "", "<init>", "()V", "createFavorite", "Lcom/go/disney/disneycruise/onboard/data/favorites/model/Favorite;", "id", "", "name", "type", "isFavorite", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FavoritesUtils {
    public static final FavoritesUtils INSTANCE = new FavoritesUtils();

    private FavoritesUtils() {
    }

    public final Favorite createFavorite(String id, String name, String type, boolean isFavorite) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        if (StringsKt.contains$default((CharSequence) type, (CharSequence) Constants.SEMICOLON, false, 2, (Object) null)) {
            str = type;
            str2 = (String) CollectionsKt.first(StringsKt.split$default((CharSequence) type, new String[]{Constants.SEMICOLON}, false, 0, 6, (Object) null));
        } else {
            str = type;
            str2 = str;
        }
        return new Favorite(id, name, str2, StringsKt.contains$default((CharSequence) str, (CharSequence) "=", false, 2, (Object) null) ? (String) CollectionsKt.last(StringsKt.split$default((CharSequence) str, new String[]{"="}, false, 0, 6, (Object) null)) : str, isFavorite);
    }
}
