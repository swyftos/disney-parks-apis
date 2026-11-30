package com.go.disney.disneycruise.onboard.content.data.local;

import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FutureCruiseContentDao {
    public static final String COLUMN_BOOK_PLACEHOLDER = "bookPlaceholder";
    public static final String COLUMN_DASHBOARD = "dashboard";
    public static final String COLUMN_HOW_DOES_IT_WORK = "howDoesItWorkDetails";
    public static final String COLUMN_LANDING = "landing";

    abstract void deleteTemplates();

    abstract void insertTemplate(Template template);

    public abstract Template loadTemplate(String column);

    public void update(FutureCruiseContent futureCruiseContent) {
        insertTemplates(futureCruiseContent);
    }

    private void insertTemplates(FutureCruiseContent futureCruiseContent) {
        deleteTemplates();
        if (futureCruiseContent.getLanding() != null) {
            futureCruiseContent.getLanding().setName(COLUMN_LANDING);
            insertTemplate(futureCruiseContent.getLanding());
        }
        if (futureCruiseContent.getHowDoesItWorkDetails() != null) {
            futureCruiseContent.getHowDoesItWorkDetails().setName(COLUMN_HOW_DOES_IT_WORK);
            insertTemplate(futureCruiseContent.getHowDoesItWorkDetails());
        }
        if (futureCruiseContent.getBookPlaceholder() != null) {
            futureCruiseContent.getBookPlaceholder().setName(COLUMN_BOOK_PLACEHOLDER);
            insertTemplate(futureCruiseContent.getBookPlaceholder());
        }
        if (futureCruiseContent.getDashboardTemplate() != null) {
            insertTemplate(futureCruiseContent.getDashboardTemplate());
        }
    }
}
