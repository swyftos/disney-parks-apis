package com.disney.cruise.disneycruise.utils;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.model.Favorite;
import com.disney.cruise.disneycruise.model.FavoriteLocal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FavoritesUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/FavoritesUtils;", "", "<init>", "()V", "mapperListFavorites", "", "Lcom/disney/cruise/disneycruise/model/FavoriteLocal;", "favoritesWithoutSync", "", "mapperListToFavorite", "Lcom/disney/cruise/disneycruise/model/Favorite;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFavoritesUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FavoritesUtils.kt\ncom/disney/cruise/disneycruise/utils/FavoritesUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1863#2,2:73\n1863#2,2:75\n*S KotlinDebug\n*F\n+ 1 FavoritesUtils.kt\ncom/disney/cruise/disneycruise/utils/FavoritesUtils\n*L\n16#1:73,2\n46#1:75,2\n*E\n"})
public final class FavoritesUtils {
    public static final FavoritesUtils INSTANCE = new FavoritesUtils();

    private FavoritesUtils() {
    }

    public final List<FavoriteLocal> mapperListFavorites(List<FavoriteLocal> favoritesWithoutSync) {
        Intrinsics.checkNotNullParameter(favoritesWithoutSync, "favoritesWithoutSync");
        ArrayList arrayList = new ArrayList();
        for (FavoriteLocal favoriteLocal : favoritesWithoutSync) {
            if (StringsKt.contains$default(favoriteLocal.getTypeId(), ";", false, 2, (Object) null) || StringsKt.contains$default(favoriteLocal.getTypeId(), "=", false, 2, (Object) null)) {
                arrayList.add(new FavoriteLocal(favoriteLocal.getFavoriteId(), favoriteLocal.getFavoriteName(), (String) CollectionsKt.first(StringsKt.split$default(favoriteLocal.getTypeId(), new String[]{";"}, false, 0, 6, (Object) null)), (String) CollectionsKt.last(StringsKt.split$default(favoriteLocal.getTypeId(), new String[]{"="}, false, 0, 6, (Object) null)), favoriteLocal.getMyFavorite(), favoriteLocal.getSynced()));
            } else {
                arrayList.add(new FavoriteLocal(favoriteLocal.getFavoriteId(), favoriteLocal.getFavoriteName(), favoriteLocal.getTypeId(), favoriteLocal.getTypeName(), favoriteLocal.getMyFavorite(), favoriteLocal.getSynced()));
            }
        }
        return arrayList;
    }

    public final List<Favorite> mapperListToFavorite(List<FavoriteLocal> favoritesWithoutSync) {
        Intrinsics.checkNotNullParameter(favoritesWithoutSync, "favoritesWithoutSync");
        ArrayList arrayList = new ArrayList();
        for (FavoriteLocal favoriteLocal : favoritesWithoutSync) {
            if (StringsKt.contains$default(favoriteLocal.getTypeId(), ";", false, 2, (Object) null) || StringsKt.contains$default(favoriteLocal.getTypeId(), "=", false, 2, (Object) null)) {
                arrayList.add(new Favorite(favoriteLocal.getFavoriteId(), favoriteLocal.getFavoriteName(), (String) CollectionsKt.first(StringsKt.split$default(favoriteLocal.getTypeId(), new String[]{";"}, false, 0, 6, (Object) null)), (String) CollectionsKt.last(StringsKt.split$default(favoriteLocal.getTypeId(), new String[]{"="}, false, 0, 6, (Object) null)), favoriteLocal.getMyFavorite()));
            } else {
                arrayList.add(new Favorite(favoriteLocal.getFavoriteId(), favoriteLocal.getFavoriteName(), favoriteLocal.getTypeId(), favoriteLocal.getTypeName(), favoriteLocal.getMyFavorite()));
            }
        }
        return arrayList;
    }
}
