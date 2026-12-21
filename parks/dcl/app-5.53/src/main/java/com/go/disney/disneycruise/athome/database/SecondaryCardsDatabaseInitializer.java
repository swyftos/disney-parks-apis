package com.go.disney.disneycruise.athome.database;

import android.os.AsyncTask;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class SecondaryCardsDatabaseInitializer extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;
    private String confirmationNo;
    private SecondaryCardDbListener listener;
    private SecondaryCardsDatabase mDb;
    private SecondaryCardEntity secondaryCards;

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Object doInBackground(Object[] params) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "SecondaryCardsDatabaseInitializer#doInBackground", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "SecondaryCardsDatabaseInitializer#doInBackground", (ArrayList) null);
        }
        List<Integer> listDoInBackground = doInBackground((String[]) params);
        TraceMachine.exitMethod();
        return listDoInBackground;
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(Object records) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "SecondaryCardsDatabaseInitializer#onPostExecute", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "SecondaryCardsDatabaseInitializer#onPostExecute", (ArrayList) null);
        }
        onPostExecute((List<Integer>) records);
        TraceMachine.exitMethod();
    }

    public SecondaryCardsDatabaseInitializer(SecondaryCardsDatabase db) {
        this.mDb = db;
    }

    public SecondaryCardsDatabaseInitializer(SecondaryCardsDatabase db, SecondaryCardEntity secondaryCards) {
        this.secondaryCards = secondaryCards;
        this.mDb = db;
    }

    public SecondaryCardsDatabaseInitializer(SecondaryCardDbListener listener, SecondaryCardsDatabase db, String confirmationNo) {
        this.confirmationNo = confirmationNo;
        this.mDb = db;
        this.listener = listener;
    }

    protected List<Integer> doInBackground(String... params) {
        byte b = 0;
        String str = params[0];
        str.getClass();
        switch (str.hashCode()) {
            case -1643887555:
                if (!str.equals(Constants.SECONDARY_CARD_DB_FETCH)) {
                    b = -1;
                }
                break;
            case 521599080:
                b = !str.equals(Constants.SECONDARY_CARD_DB_DELETE) ? (byte) -1 : (byte) 1;
                break;
            case 673265014:
                b = !str.equals(Constants.SECONDARY_CARD_DB_INSERT) ? (byte) -1 : (byte) 2;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return fetch(this.mDb, this.confirmationNo);
            case 1:
                delete(this.mDb);
                return null;
            case 2:
                insert(this.mDb);
                return null;
            default:
                return null;
        }
    }

    protected void onPostExecute(List<Integer> records) {
        SecondaryCardDbListener secondaryCardDbListener = this.listener;
        if (secondaryCardDbListener != null) {
            secondaryCardDbListener.onFetchCompleted(records);
        }
    }

    public void insert(SecondaryCardsDatabase db) {
        db.getSecondaryCardsDao().putCard(this.secondaryCards);
    }

    public List<Integer> fetch(SecondaryCardsDatabase db, String confirmationNo) {
        return db.getSecondaryCardsDao().getCardsListByID(confirmationNo);
    }

    public void delete(SecondaryCardsDatabase db) {
        db.clearAllTables();
    }
}
