package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class GoingAshoreInfoDao_Impl implements GoingAshoreInfoDao {
    private final RoomDatabase __db;

    public GoingAshoreInfoDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.local.GoingAshoreInfoDao
    public LiveData<List<ArticleItem>> getGoingAshoreInfoLiveData(final String voyageDayId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Article.article_title as title, Article.article_contents as contents FROM Article JOIN PortTipsTopic ON Article.article_id = PortTipsTopic.portTipsTopic_article_id WHERE PortTipsTopic.voyageDay_id = ? ORDER BY PortTipsTopic.portTipsTopic_sortOrder", 1);
        roomSQLiteQueryAcquire.bindString(1, voyageDayId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Article", "PortTipsTopic"}, false, new Callable<List<ArticleItem>>() { // from class: com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.local.GoingAshoreInfoDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List<ArticleItem> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(GoingAshoreInfoDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ArticleItem articleItem = new ArticleItem();
                        articleItem.setTitle(cursorQuery.getString(0));
                        articleItem.setContents(cursorQuery.getString(1));
                        arrayList.add(articleItem);
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
