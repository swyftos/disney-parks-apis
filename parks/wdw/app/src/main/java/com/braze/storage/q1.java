package com.braze.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class q1 {
    public final SharedPreferences a;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public q1(Context context, String str, String str2) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context.getSharedPreferences("com.appboy.storage.appboy_event_storage" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
    }

    public static final String a(Ref.ObjectRef objectRef, String str) {
        return "Could not create BrazeEvent from [serialized event string=" + objectRef.element + ", unique identifier=" + str + "] ... Deleting!";
    }

    public static final String c(com.braze.models.k kVar) {
        return "Adding event to storage with uid " + ((com.braze.models.outgoing.event.b) kVar).d();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Collection b() throws NoWhenBranchMatchedException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Map<String, ?> all = this.a.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            final String key = entry.getKey();
            Object value = entry.getValue();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = ResidentOffersDataFactory.EMPTY_STRING;
            try {
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                objectRef.element = (String) value;
                Intrinsics.checkNotNull(key);
                com.braze.models.k kVarE = com.braze.models.outgoing.event.b.g.e((String) value, key);
                if (kVarE != null) {
                    linkedHashSet.add(kVarE);
                }
            } catch (Exception e) {
                q1 q1Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) q1Var, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.h4
                    public final Object invoke() {
                        return com.braze.storage.q1.a(objectRef, key);
                    }
                }, 4, (Object) null);
                SharedPreferences.Editor editorEdit = q1Var.a.edit();
                editorEdit.remove(key);
                editorEdit.apply();
                Unit unit = Unit.INSTANCE;
                this = q1Var;
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.k kVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kVar, "event");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.g4
            public final Object invoke() {
                return com.braze.storage.q1.c(kVar);
            }
        }, 7, (Object) null);
        SharedPreferences.Editor editorEdit = this.a.edit();
        String str = ((com.braze.models.outgoing.event.b) kVar).d;
        kVar.getClass();
        JSONObject jsonKey = ((com.braze.models.outgoing.event.b) kVar).getKey();
        String string = jsonKey == null ? jsonKey.toString() : JSONObjectInstrumentation.toString(jsonKey);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        editorEdit.putString(str, string).apply();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(Set set) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(set, "events");
        SharedPreferences.Editor editorEdit = this.a.edit();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            final String str = ((com.braze.models.outgoing.event.b) ((com.braze.models.k) it.next())).d;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.i4
                public final Object invoke() {
                    return com.braze.storage.q1.a(str);
                }
            }, 7, (Object) null);
            editorEdit.remove(str);
        }
        editorEdit.apply();
    }

    public static final String a(String str) {
        return "Deleting event from storage with uid " + str;
    }
}
