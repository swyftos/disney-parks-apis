package com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.local;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class HelpCenterDao_Impl implements HelpCenterDao {
    private final RoomDatabase __db;

    public HelpCenterDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.local.HelpCenterDao
    public LiveData<List<ArticleItem>> getHelpCenterArticleItemsLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Article.article_title as title, Article.article_contents as contents FROM Article JOIN HelpCenterTopic ON HelpCenterTopic.helpCenterTopic_article_id = Article.article_id ORDER BY HelpCenterTopic.helpCenterTopic_sort_order", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Article", "HelpCenterTopic"}, false, new Callable<List<ArticleItem>>() { // from class: com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.local.HelpCenterDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List<ArticleItem> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(HelpCenterDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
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
