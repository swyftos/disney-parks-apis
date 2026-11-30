package l9;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u000f\u0017\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0016\u0010#\u001a\u0004\u0018\u00010 8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ll9/i;", "Lr9/d;", "Landroidx/room/g;", "delegate", "Ll9/b;", "autoCloser", "<init>", "(Lr9/d;Ll9/b;)V", ResidentOffersDataFactory.EMPTY_STRING, "close", "()V", ResidentOffersDataFactory.EMPTY_STRING, "enabled", "setWriteAheadLoggingEnabled", "(Z)V", "a", "Lr9/d;", "getDelegate", "()Lr9/d;", "b", "Ll9/b;", "()Ll9/b;", "Ll9/i$a;", "c", "Ll9/i$a;", "autoClosingDb", "Lr9/c;", "getWritableDatabase", "()Lr9/c;", "writableDatabase", "getReadableDatabase", "readableDatabase", ResidentOffersDataFactory.EMPTY_STRING, "getDatabaseName", "()Ljava/lang/String;", "databaseName", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements r9.d, androidx.coroutines.g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final r9.d delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final l9.b autoCloser;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final a autoClosingDb;

    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'JE\u0010,\u001a\u00020!2\u0006\u0010 \u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010\t2\u0012\u0010+\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010*\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J)\u00101\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0010\u00100\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010*0)H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0012H\u0016¢\u0006\u0004\b3\u0010\u0014J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\bJ\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R$\u00108\u001a\u00020!2\u0006\u00108\u001a\u00020!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0014R\u0016\u0010@\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0014R(\u0010G\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0D\u0018\u00010C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Ll9/i$a;", "Lr9/c;", "Ll9/b;", "autoCloser", "<init>", "(Ll9/b;)V", ResidentOffersDataFactory.EMPTY_STRING, "K", "()V", ResidentOffersDataFactory.EMPTY_STRING, "sql", "Lr9/g;", "w1", "(Ljava/lang/String;)Lr9/g;", "beginTransaction", "z", "b1", "V0", ResidentOffersDataFactory.EMPTY_STRING, "p", "()Z", "query", "Landroid/database/Cursor;", "I1", "(Ljava/lang/String;)Landroid/database/Cursor;", "Lr9/f;", "E1", "(Lr9/f;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "C1", "(Lr9/f;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", ResidentOffersDataFactory.EMPTY_STRING, "conflictAlgorithm", "Landroid/content/ContentValues;", "values", ResidentOffersDataFactory.EMPTY_STRING, "f0", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "whereClause", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "whereArgs", "F1", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "F0", "(Ljava/lang/String;)V", "bindArgs", "X0", "(Ljava/lang/String;[Ljava/lang/Object;)V", "U0", "u", "close", "a", "Ll9/b;", "version", "getVersion", "()I", "t1", "(I)V", "isOpen", "getPath", "()Ljava/lang/String;", "path", "V1", "isWriteAheadLoggingEnabled", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/util/Pair;", "t", "()Ljava/util/List;", "attachedDbs", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements r9.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final l9.b autoCloser;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<r9.c, Boolean> {
            public static final b l = new b();

            b() {
                super(1, r9.c.class, "inTransaction", "inTransaction()Z", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(r9.c cVar) {
                Intrinsics.checkNotNullParameter(cVar, "p0");
                return Boolean.valueOf(cVar.p());
            }
        }

        public a(@NotNull l9.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "autoCloser");
            this.autoCloser = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit E(String str, r9.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "db");
            cVar.F0(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit F(String str, Object[] objArr, r9.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "db");
            cVar.X0(str, objArr);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long H(String str, int i, ContentValues contentValues, r9.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "db");
            return cVar.f0(str, i, contentValues);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object M(r9.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "it");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int Q(String str, int i, ContentValues contentValues, String str2, Object[] objArr, r9.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "db");
            return cVar.F1(str, i, contentValues, str2, objArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(int i, r9.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "db");
            cVar.t1(i);
            return Unit.INSTANCE;
        }

        @Override // r9.c
        @NotNull
        public Cursor C1(@NotNull r9.f query, @Nullable CancellationSignal cancellationSignal) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(this.autoCloser.j().C1(query, cancellationSignal), this.autoCloser);
            } catch (Throwable th2) {
                this.autoCloser.g();
                throw th2;
            }
        }

        @Override // r9.c
        @NotNull
        public Cursor E1(@NotNull r9.f query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(this.autoCloser.j().E1(query), this.autoCloser);
            } catch (Throwable th2) {
                this.autoCloser.g();
                throw th2;
            }
        }

        @Override // r9.c
        public void F0(@NotNull final String sql) throws SQLException {
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.autoCloser.h(new Function1() { // from class: l9.e
                public final Object invoke(Object obj) {
                    return i.a.E(sql, (r9.c) obj);
                }
            });
        }

        @Override // r9.c
        public int F1(@NotNull final String table, final int conflictAlgorithm, @NotNull final ContentValues values, @Nullable final String whereClause, @Nullable final Object[] whereArgs) {
            Intrinsics.checkNotNullParameter(table, "table");
            Intrinsics.checkNotNullParameter(values, "values");
            return ((Number) this.autoCloser.h(new Function1() { // from class: l9.d
                public final Object invoke(Object obj) {
                    return Integer.valueOf(i.a.Q(table, conflictAlgorithm, values, whereClause, whereArgs, (r9.c) obj));
                }
            })).intValue();
        }

        @Override // r9.c
        @NotNull
        public Cursor I1(@NotNull String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(this.autoCloser.j().I1(query), this.autoCloser);
            } catch (Throwable th2) {
                this.autoCloser.g();
                throw th2;
            }
        }

        public final void K() {
            this.autoCloser.h(new Function1() { // from class: l9.f
                public final Object invoke(Object obj) {
                    return i.a.M((r9.c) obj);
                }
            });
        }

        @Override // r9.c
        public boolean U0() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // r9.c
        public void V0() {
            r9.c delegateDatabase = this.autoCloser.getDelegateDatabase();
            Intrinsics.checkNotNull(delegateDatabase);
            delegateDatabase.V0();
        }

        @Override // r9.c
        public boolean V1() {
            return ((Boolean) this.autoCloser.h(new PropertyReference1Impl() { // from class: l9.i.a.c
                public Object get(Object obj) {
                    return Boolean.valueOf(((r9.c) obj).V1());
                }
            })).booleanValue();
        }

        @Override // r9.c
        public void X0(@NotNull final String sql, @NotNull final Object[] bindArgs) throws SQLException {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
            this.autoCloser.h(new Function1() { // from class: l9.g
                public final Object invoke(Object obj) {
                    return i.a.F(sql, bindArgs, (r9.c) obj);
                }
            });
        }

        @Override // r9.c
        public void b1() {
            try {
                r9.c delegateDatabase = this.autoCloser.getDelegateDatabase();
                Intrinsics.checkNotNull(delegateDatabase);
                delegateDatabase.b1();
            } finally {
                this.autoCloser.g();
            }
        }

        @Override // r9.c
        public void beginTransaction() {
            try {
                this.autoCloser.j().beginTransaction();
            } catch (Throwable th2) {
                this.autoCloser.g();
                throw th2;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.autoCloser.f();
        }

        @Override // r9.c
        public long f0(@NotNull final String table, final int conflictAlgorithm, @NotNull final ContentValues values) throws SQLException {
            Intrinsics.checkNotNullParameter(table, "table");
            Intrinsics.checkNotNullParameter(values, "values");
            return ((Number) this.autoCloser.h(new Function1() { // from class: l9.h
                public final Object invoke(Object obj) {
                    return Long.valueOf(i.a.H(table, conflictAlgorithm, values, (r9.c) obj));
                }
            })).longValue();
        }

        @Override // r9.c
        @Nullable
        public String getPath() {
            return (String) this.autoCloser.h(new PropertyReference1Impl() { // from class: l9.i.a.d
                public Object get(Object obj) {
                    return ((r9.c) obj).getPath();
                }
            });
        }

        @Override // r9.c
        public int getVersion() {
            return ((Number) this.autoCloser.h(new MutablePropertyReference1Impl() { // from class: l9.i.a.e
                public Object get(Object obj) {
                    return Integer.valueOf(((r9.c) obj).getVersion());
                }

                public void set(Object obj, Object obj2) {
                    ((r9.c) obj).t1(((Number) obj2).intValue());
                }
            })).intValue();
        }

        @Override // r9.c
        public boolean isOpen() {
            return this.autoCloser.m();
        }

        @Override // r9.c
        public boolean p() {
            if (this.autoCloser.getDelegateDatabase() == null) {
                return false;
            }
            return ((Boolean) this.autoCloser.h(b.l)).booleanValue();
        }

        @Override // r9.c
        @Nullable
        public List<Pair<String, String>> t() {
            return (List) this.autoCloser.h(new PropertyReference1Impl() { // from class: l9.i.a.a
                public Object get(Object obj) {
                    return ((r9.c) obj).t();
                }
            });
        }

        @Override // r9.c
        public void t1(final int i) {
            this.autoCloser.h(new Function1() { // from class: l9.c
                public final Object invoke(Object obj) {
                    return i.a.q(i, (r9.c) obj);
                }
            });
        }

        @Override // r9.c
        public void u() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // r9.c
        @NotNull
        public r9.g w1(@NotNull String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            return new b(sql, this.autoCloser);
        }

        @Override // r9.c
        public void z() {
            try {
                this.autoCloser.j().z();
            } catch (Throwable th2) {
                this.autoCloser.g();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001-B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010!\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010!\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001e\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010>R\u001e\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010@¨\u0006B"}, d2 = {"Ll9/i$b;", "Lr9/g;", ResidentOffersDataFactory.EMPTY_STRING, "sql", "Ll9/b;", "autoCloser", "<init>", "(Ljava/lang/String;Ll9/b;)V", "T", "Lkotlin/Function1;", "block", "K", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", ResidentOffersDataFactory.EMPTY_STRING, "columnType", "index", ResidentOffersDataFactory.EMPTY_STRING, "q", "(II)V", "Lr9/e;", "query", "m", "(Lr9/e;)V", "close", "()V", "execute", "v", "()I", ResidentOffersDataFactory.EMPTY_STRING, "r1", "()J", "h", "(I)V", "value", "f", "(IJ)V", ResidentOffersDataFactory.EMPTY_STRING, "i", "(ID)V", "P", "(ILjava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "g", "(I[B)V", "n", "a", "Ljava/lang/String;", "b", "Ll9/b;", ResidentOffersDataFactory.EMPTY_STRING, "c", "[I", "bindingTypes", ResidentOffersDataFactory.EMPTY_STRING, "d", "[J", "longBindings", ResidentOffersDataFactory.EMPTY_STRING, "e", "[D", "doubleBindings", ResidentOffersDataFactory.EMPTY_STRING, "[Ljava/lang/String;", "stringBindings", "[[B", "blobBindings", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class b implements r9.g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String sql;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final l9.b autoCloser;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private int[] bindingTypes;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private long[] longBindings;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private double[] doubleBindings;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        private String[] stringBindings;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        private byte[][] blobBindings;

        public b(@NotNull String str, @NotNull l9.b bVar) {
            Intrinsics.checkNotNullParameter(str, "sql");
            Intrinsics.checkNotNullParameter(bVar, "autoCloser");
            this.sql = str;
            this.autoCloser = bVar;
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit E(r9.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "statement");
            gVar.execute();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long F(r9.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "obj");
            return gVar.r1();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int H(r9.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "obj");
            return gVar.v();
        }

        private final <T> T K(final Function1<? super r9.g, ? extends T> block) {
            return (T) this.autoCloser.h(new Function1() { // from class: l9.m
                public final Object invoke(Object obj) {
                    return i.b.M(this.a, block, (r9.c) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object M(b bVar, Function1 function1, r9.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "db");
            r9.g gVarW1 = cVar.w1(bVar.sql);
            bVar.m(gVarW1);
            return function1.invoke(gVarW1);
        }

        private final void m(r9.e query) {
            int length = this.bindingTypes.length;
            for (int i = 1; i < length; i++) {
                int i2 = this.bindingTypes[i];
                if (i2 == 1) {
                    query.f(i, this.longBindings[i]);
                } else if (i2 == 2) {
                    query.i(i, this.doubleBindings[i]);
                } else if (i2 == 3) {
                    String str = this.stringBindings[i];
                    Intrinsics.checkNotNull(str);
                    query.P(i, str);
                } else if (i2 == 4) {
                    byte[] bArr = this.blobBindings[i];
                    Intrinsics.checkNotNull(bArr);
                    query.g(i, bArr);
                } else if (i2 == 5) {
                    query.h(i);
                }
            }
        }

        private final void q(int columnType, int index) {
            int i = index + 1;
            int[] iArr = this.bindingTypes;
            if (iArr.length < i) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                this.bindingTypes = iArrCopyOf;
            }
            if (columnType == 1) {
                long[] jArr = this.longBindings;
                if (jArr.length < i) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i);
                    Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
                    this.longBindings = jArrCopyOf;
                    return;
                }
                return;
            }
            if (columnType == 2) {
                double[] dArr = this.doubleBindings;
                if (dArr.length < i) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i);
                    Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
                    this.doubleBindings = dArrCopyOf;
                    return;
                }
                return;
            }
            if (columnType == 3) {
                String[] strArr = this.stringBindings;
                if (strArr.length < i) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.stringBindings = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (columnType != 4) {
                return;
            }
            byte[][] bArr = this.blobBindings;
            if (bArr.length < i) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
                this.blobBindings = (byte[][]) objArrCopyOf2;
            }
        }

        @Override // r9.e
        public void P(int index, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            q(3, index);
            this.bindingTypes[index] = 3;
            this.stringBindings[index] = value;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            n();
        }

        @Override // r9.g
        public void execute() {
            K(new Function1() { // from class: l9.l
                public final Object invoke(Object obj) {
                    return i.b.E((r9.g) obj);
                }
            });
        }

        @Override // r9.e
        public void f(int index, long value) {
            q(1, index);
            this.bindingTypes[index] = 1;
            this.longBindings[index] = value;
        }

        @Override // r9.e
        public void g(int index, @NotNull byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            q(4, index);
            this.bindingTypes[index] = 4;
            this.blobBindings[index] = value;
        }

        @Override // r9.e
        public void h(int index) {
            q(5, index);
            this.bindingTypes[index] = 5;
        }

        @Override // r9.e
        public void i(int index, double value) {
            q(2, index);
            this.bindingTypes[index] = 2;
            this.doubleBindings[index] = value;
        }

        public void n() {
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        @Override // r9.g
        public long r1() {
            return ((Number) K(new Function1() { // from class: l9.k
                public final Object invoke(Object obj) {
                    return Long.valueOf(i.b.F((r9.g) obj));
                }
            })).longValue();
        }

        @Override // r9.g
        public int v() {
            return ((Number) K(new Function1() { // from class: l9.j
                public final Object invoke(Object obj) {
                    return Integer.valueOf(i.b.H((r9.g) obj));
                }
            })).intValue();
        }
    }

    @Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u0014J \u0010\u001e\u001a\u00020\n2\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010 \u001a\u00020\n2\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b \u0010\u001fJ \u0010!\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b!\u0010\"J6\u0010$\u001a(\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c \u001d*\u0014\u0012\u000e\b\u0001\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c\u0018\u00010#0#H\u0096\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b&\u0010\fJ \u0010(\u001a\n \u001d*\u0004\u0018\u00010'0'2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b(\u0010)J \u0010*\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b*\u0010\"J(\u0010-\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\n2\u000e\u0010,\u001a\n \u001d*\u0004\u0018\u00010+0+H\u0096\u0001¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b0\u00101J\u0018\u00102\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b2\u00103J\u0018\u00105\u001a\u0002042\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b5\u00106J\u0018\u00108\u001a\u0002072\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b8\u00109J\u0018\u0010;\u001a\u00020:2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b=\u00103J\u0018\u0010>\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b>\u0010\u0011J\u0010\u0010?\u001a\u00020\u0007H\u0097\u0001¢\u0006\u0004\b?\u0010\tJ\u0010\u0010@\u001a\u00020\u000fH\u0097\u0001¢\u0006\u0004\b@\u0010\u0014J\u0010\u0010A\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\bA\u0010\u0014J \u0010C\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010B0BH\u0096\u0001¢\u0006\u0004\bC\u0010DJ \u0010E\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010B0BH\u0096\u0001¢\u0006\u0004\bE\u0010DJ \u0010G\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010F0FH\u0096\u0001¢\u0006\u0004\bG\u0010HJ \u0010I\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010F0FH\u0096\u0001¢\u0006\u0004\bI\u0010HJ0\u0010L\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010J0J2\u000e\u0010,\u001a\n \u001d*\u0004\u0018\u00010K0KH\u0096\u0001¢\u0006\u0004\bL\u0010MJ\u0018\u0010N\u001a\n \u001d*\u0004\u0018\u00010K0KH\u0096\u0001¢\u0006\u0004\bN\u0010OJ\u0010\u0010P\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\bP\u0010\u0014J \u0010R\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010Q0QH\u0096\u0001¢\u0006\u0004\bR\u0010SJ\u0018\u0010T\u001a\n \u001d*\u0004\u0018\u00010Q0QH\u0096\u0001¢\u0006\u0004\bT\u0010UJ(\u0010V\u001a\n \u001d*\u0004\u0018\u00010Q0Q2\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010Q0QH\u0096\u0001¢\u0006\u0004\bV\u0010WR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006\\"}, d2 = {"Ll9/i$c;", "Landroid/database/Cursor;", "delegate", "Ll9/b;", "autoCloser", "<init>", "(Landroid/database/Cursor;Ll9/b;)V", ResidentOffersDataFactory.EMPTY_STRING, "close", "()V", ResidentOffersDataFactory.EMPTY_STRING, "getCount", "()I", "getPosition", "p0", ResidentOffersDataFactory.EMPTY_STRING, "move", "(I)Z", "moveToPosition", "moveToFirst", "()Z", "moveToLast", "moveToNext", "moveToPrevious", "isFirst", "isLast", "isBeforeFirst", "isAfterLast", ResidentOffersDataFactory.EMPTY_STRING, "kotlin.jvm.PlatformType", "getColumnIndex", "(Ljava/lang/String;)I", "getColumnIndexOrThrow", "getColumnName", "(I)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "getColumnNames", "()[Ljava/lang/String;", "getColumnCount", ResidentOffersDataFactory.EMPTY_STRING, "getBlob", "(I)[B", "getString", "Landroid/database/CharArrayBuffer;", "p1", "copyStringToBuffer", "(ILandroid/database/CharArrayBuffer;)V", ResidentOffersDataFactory.EMPTY_STRING, "getShort", "(I)S", "getInt", "(I)I", ResidentOffersDataFactory.EMPTY_STRING, "getLong", "(I)J", ResidentOffersDataFactory.EMPTY_STRING, "getFloat", "(I)F", ResidentOffersDataFactory.EMPTY_STRING, "getDouble", "(I)D", "getType", "isNull", "deactivate", "requery", "isClosed", "Landroid/database/ContentObserver;", "registerContentObserver", "(Landroid/database/ContentObserver;)V", "unregisterContentObserver", "Landroid/database/DataSetObserver;", "registerDataSetObserver", "(Landroid/database/DataSetObserver;)V", "unregisterDataSetObserver", "Landroid/content/ContentResolver;", "Landroid/net/Uri;", "setNotificationUri", "(Landroid/content/ContentResolver;Landroid/net/Uri;)V", "getNotificationUri", "()Landroid/net/Uri;", "getWantsAllOnMoveCalls", "Landroid/os/Bundle;", "setExtras", "(Landroid/os/Bundle;)V", "getExtras", "()Landroid/os/Bundle;", "respond", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "a", "Landroid/database/Cursor;", "b", "Ll9/b;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c implements Cursor {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final Cursor delegate;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final l9.b autoCloser;

        public c(@NotNull Cursor cursor, @NotNull l9.b bVar) {
            Intrinsics.checkNotNullParameter(cursor, "delegate");
            Intrinsics.checkNotNullParameter(bVar, "autoCloser");
            this.delegate = cursor;
            this.autoCloser = bVar;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
            this.autoCloser.g();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int p0, CharArrayBuffer p1) {
            this.delegate.copyStringToBuffer(p0, p1);
        }

        @Override // android.database.Cursor
        @Deprecated(message = "Deprecated in Java")
        public void deactivate() {
            this.delegate.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int p0) {
            return this.delegate.getBlob(p0);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.delegate.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String p0) {
            return this.delegate.getColumnIndex(p0);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String p0) {
            return this.delegate.getColumnIndexOrThrow(p0);
        }

        @Override // android.database.Cursor
        public String getColumnName(int p0) {
            return this.delegate.getColumnName(p0);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.delegate.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.delegate.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int p0) {
            return this.delegate.getDouble(p0);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.delegate.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int p0) {
            return this.delegate.getFloat(p0);
        }

        @Override // android.database.Cursor
        public int getInt(int p0) {
            return this.delegate.getInt(p0);
        }

        @Override // android.database.Cursor
        public long getLong(int p0) {
            return this.delegate.getLong(p0);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return this.delegate.getNotificationUri();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.delegate.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int p0) {
            return this.delegate.getShort(p0);
        }

        @Override // android.database.Cursor
        public String getString(int p0) {
            return this.delegate.getString(p0);
        }

        @Override // android.database.Cursor
        public int getType(int p0) {
            return this.delegate.getType(p0);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.delegate.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.delegate.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.delegate.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.delegate.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.delegate.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.delegate.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int p0) {
            return this.delegate.isNull(p0);
        }

        @Override // android.database.Cursor
        public boolean move(int p0) {
            return this.delegate.move(p0);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.delegate.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.delegate.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.delegate.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int p0) {
            return this.delegate.moveToPosition(p0);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.delegate.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver p0) {
            this.delegate.registerContentObserver(p0);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver p0) {
            this.delegate.registerDataSetObserver(p0);
        }

        @Override // android.database.Cursor
        @Deprecated(message = "Deprecated in Java")
        public boolean requery() {
            return this.delegate.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle p0) {
            return this.delegate.respond(p0);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle p0) {
            this.delegate.setExtras(p0);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver p0, Uri p1) {
            this.delegate.setNotificationUri(p0, p1);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver p0) {
            this.delegate.unregisterContentObserver(p0);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver p0) {
            this.delegate.unregisterDataSetObserver(p0);
        }
    }

    public i(@NotNull r9.d dVar, @NotNull l9.b bVar) {
        Intrinsics.checkNotNullParameter(dVar, "delegate");
        Intrinsics.checkNotNullParameter(bVar, "autoCloser");
        this.delegate = dVar;
        this.autoCloser = bVar;
        this.autoClosingDb = new a(bVar);
        bVar.l(getDelegate());
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final l9.b getAutoCloser() {
        return this.autoCloser;
    }

    @Override // r9.d, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.autoClosingDb.close();
    }

    @Override // r9.d
    @Nullable
    /* JADX INFO: renamed from: getDatabaseName */
    public String getName() {
        return this.delegate.getName();
    }

    @Override // androidx.coroutines.g
    @NotNull
    public r9.d getDelegate() {
        return this.delegate;
    }

    @Override // r9.d
    @NotNull
    public r9.c getReadableDatabase() {
        this.autoClosingDb.K();
        return this.autoClosingDb;
    }

    @Override // r9.d
    @NotNull
    public r9.c getWritableDatabase() {
        this.autoClosingDb.K();
        return this.autoClosingDb;
    }

    @Override // r9.d
    public void setWriteAheadLoggingEnabled(boolean enabled) {
        this.delegate.setWriteAheadLoggingEnabled(enabled);
    }
}
