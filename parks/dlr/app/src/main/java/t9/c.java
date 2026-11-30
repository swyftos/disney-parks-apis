package t9;

import android.database.Cursor;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r9.f;
import r9.g;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00192\u00020\u0001:\u0005\u000b\u001a\r\u0019\u0013B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0015\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u0082\u0001\u0004\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lt9/c;", "Lq9/d;", "Lr9/c;", "db", "", "sql", "<init>", "(Lr9/c;Ljava/lang/String;)V", "", "u", "()V", "a", "Lr9/c;", "b", "()Lr9/c;", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "", "c", "Z", "isClosed", "()Z", "q", "(Z)V", "d", "e", "Lt9/c$b;", "Lt9/c$c;", "Lt9/c$d;", "Lt9/c$e;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c implements q9.d {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final r9.c db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String sql;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: t9.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u000b\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lt9/c$a;", "", "<init>", "()V", "", "prefix", "sql", "Lt9/c$a$b;", "e", "(Ljava/lang/String;Ljava/lang/String;)Lt9/c$a$b;", "Lt9/c$a$a;", "b", "(Ljava/lang/String;Ljava/lang/String;)Lt9/c$a$a;", "", "f", "(Ljava/lang/String;)Z", "s", "", "d", "(Ljava/lang/String;)I", "Lr9/c;", "db", "Lt9/c;", "a", "(Lr9/c;Ljava/lang/String;)Lt9/c;", "c", "(Ljava/lang/String;)Ljava/lang/String;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: t9.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lt9/c$a$a;", "", "<init>", "()V", "a", "Lt9/c$a$a$a;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private static abstract class AbstractC0309a {

            /* JADX INFO: renamed from: t9.c$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lt9/c$a$a$a;", "Lt9/c$a$a;", "<init>", "()V", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class C0310a extends AbstractC0309a {

                @NotNull
                public static final C0310a a = new C0310a();

                private C0310a() {
                    super(null);
                }
            }

            public /* synthetic */ AbstractC0309a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private AbstractC0309a() {
            }
        }

        /* JADX INFO: renamed from: t9.c$a$b */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lt9/c$a$b;", "", "<init>", "(Ljava/lang/String;I)V", "END", "ROLLBACK", "BEGIN_EXCLUSIVE", "BEGIN_IMMEDIATE", "BEGIN_DEFERRED", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private enum b {
            END,
            ROLLBACK,
            BEGIN_EXCLUSIVE,
            BEGIN_IMMEDIATE,
            BEGIN_DEFERRED;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<b> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final AbstractC0309a b(String prefix, String sql) {
            if (Intrinsics.areEqual(prefix, "PRA")) {
                String lowerCase = sql.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default(StringsKt.substringAfter(lowerCase, "journal_mode", ""), "=", false, 2, (Object) null)) {
                    return AbstractC0309a.C0310a.a;
                }
            }
            return null;
        }

        private final int d(String s) {
            String str;
            int i;
            int length = s.length() - 2;
            if (length < 0) {
                return -1;
            }
            int i2 = 0;
            while (i2 < length) {
                char cCharAt = s.charAt(i2);
                if (Intrinsics.compare(cCharAt, 32) <= 0) {
                    i2++;
                } else {
                    if (cCharAt != '-') {
                        str = s;
                        if (cCharAt == '/') {
                            int iIndexOf$default = i2 + 1;
                            if (str.charAt(iIndexOf$default) == '*') {
                                do {
                                    String str2 = str;
                                    iIndexOf$default = StringsKt.indexOf$default(str2, '*', iIndexOf$default + 1, false, 4, (Object) null);
                                    str = str2;
                                    if (iIndexOf$default >= 0) {
                                        i = iIndexOf$default + 1;
                                        if (i >= length) {
                                            break;
                                        }
                                    } else {
                                        return -1;
                                    }
                                } while (str.charAt(i) != '/');
                                i2 = iIndexOf$default + 2;
                                s = str;
                            }
                        }
                        return i2;
                    }
                    if (s.charAt(i2 + 1) != '-') {
                        return i2;
                    }
                    str = s;
                    int iIndexOf$default2 = StringsKt.indexOf$default(str, '\n', i2 + 2, false, 4, (Object) null);
                    if (iIndexOf$default2 < 0) {
                        return -1;
                    }
                    i2 = iIndexOf$default2 + 1;
                    s = str;
                }
            }
            return -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        
            if (r4.equals("END") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        
            if (r4.equals("COM") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
        
            return t9.c.Companion.b.END;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final b e(String prefix, String sql) {
            switch (prefix.hashCode()) {
                case 65636:
                    if (prefix.equals("BEG")) {
                        if (StringsKt.contains$default(sql, "EXCLUSIVE", false, 2, (Object) null)) {
                            return b.BEGIN_EXCLUSIVE;
                        }
                        return StringsKt.contains$default(sql, "IMMEDIATE", false, 2, (Object) null) ? b.BEGIN_IMMEDIATE : b.BEGIN_DEFERRED;
                    }
                    return null;
                case 66913:
                    break;
                case 68795:
                    break;
                case 81327:
                    if (prefix.equals("ROL") && !StringsKt.contains$default(sql, " TO ", false, 2, (Object) null)) {
                        return b.ROLLBACK;
                    }
                    return null;
                default:
                    return null;
            }
        }

        private final boolean f(String prefix) {
            int iHashCode = prefix.hashCode();
            if (iHashCode == 79487) {
                return prefix.equals("PRA");
            }
            if (iHashCode != 81978) {
                return iHashCode == 85954 && prefix.equals("WIT");
            }
            return prefix.equals("SEL");
        }

        @NotNull
        public final c a(@NotNull r9.c db, @NotNull String sql) {
            Intrinsics.checkNotNullParameter(db, "db");
            Intrinsics.checkNotNullParameter(sql, "sql");
            String upperCase = StringsKt.trim(sql).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            String strC = c(upperCase);
            if (strC == null) {
                return new C0311c(db, sql);
            }
            b bVarE = e(strC, upperCase);
            if (bVarE != null) {
                return new e(db, sql, bVarE);
            }
            if (b(strC, upperCase) instanceof AbstractC0309a.C0310a) {
                return new b(db, sql, new d(db, sql));
            }
            return f(strC) ? new d(db, sql) : new C0311c(db, sql);
        }

        @Nullable
        public final String c(@NotNull String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            int iD = d(sql);
            if (iD < 0 || iD > sql.length()) {
                return null;
            }
            String strSubstring = sql.substring(iD, Math.min(iD + 3, sql.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0015\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0018\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0017H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001a\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001e\u001a\u00020\u000f2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010 \u001a\u00020\u00142\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\"2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u00172\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010'\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010)\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b-\u0010*J\u0010\u0010.\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00100\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b0\u0010,J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u000501H\u0096\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b6\u00105R\u0014\u0010\u0007\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lt9/c$b;", "Lt9/c;", "Lq9/d;", "Lr9/c;", "db", "", "sql", "delegate", "<init>", "(Lr9/c;Ljava/lang/String;Lt9/c;)V", "", "B0", "()Z", "", "index", "", "value", "", "g", "(I[B)V", "", "i", "(ID)V", "", "f", "(IJ)V", "U0", "(ILjava/lang/String;)V", "h", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "", "getFloat", "(I)F", "getLong", "(I)J", "getInt", "(I)I", "getBoolean", "(I)Z", "R1", "(I)Ljava/lang/String;", "isNull", "getColumnCount", "()I", "getColumnName", "", "getColumnNames", "()Ljava/util/List;", "reset", "()V", "close", "e", "Lt9/c;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b extends c implements q9.d {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private final c delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull r9.c cVar, @NotNull String str, @NotNull c cVar2) {
            super(cVar, str, null);
            Intrinsics.checkNotNullParameter(cVar, "db");
            Intrinsics.checkNotNullParameter(str, "sql");
            Intrinsics.checkNotNullParameter(cVar2, "delegate");
            this.delegate = cVar2;
        }

        @Override // q9.d
        public boolean B0() {
            boolean zB0 = this.delegate.B0();
            if (StringsKt.equals(R1(0), "wal", true)) {
                getDb().X0();
                return zB0;
            }
            getDb().t();
            return zB0;
        }

        @Override // q9.d
        @NotNull
        public String R1(int index) {
            return this.delegate.R1(index);
        }

        @Override // q9.d
        public void U0(int index, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.delegate.U0(index, value);
        }

        @Override // q9.d, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
        }

        @Override // q9.d
        public void f(int index, long value) {
            this.delegate.f(index, value);
        }

        @Override // q9.d
        public void g(int index, @NotNull byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.delegate.g(index, value);
        }

        @Override // q9.d
        @NotNull
        public byte[] getBlob(int index) {
            return this.delegate.getBlob(index);
        }

        @Override // q9.d
        public boolean getBoolean(int index) {
            return this.delegate.getBoolean(index);
        }

        @Override // q9.d
        public int getColumnCount() {
            return this.delegate.getColumnCount();
        }

        @Override // q9.d
        @NotNull
        public String getColumnName(int index) {
            return this.delegate.getColumnName(index);
        }

        @Override // q9.d
        @NotNull
        public List<String> getColumnNames() {
            return this.delegate.getColumnNames();
        }

        @Override // q9.d
        public double getDouble(int index) {
            return this.delegate.getDouble(index);
        }

        @Override // q9.d
        public float getFloat(int index) {
            return this.delegate.getFloat(index);
        }

        @Override // q9.d
        public int getInt(int index) {
            return this.delegate.getInt(index);
        }

        @Override // q9.d
        public long getLong(int index) {
            return this.delegate.getLong(index);
        }

        @Override // q9.d
        public void h(int index) {
            this.delegate.h(index);
        }

        @Override // q9.d
        public void i(int index, double value) {
            this.delegate.i(index, value);
        }

        @Override // q9.d
        public boolean isNull(int index) {
            return this.delegate.isNull(index);
        }

        @Override // q9.d
        public void reset() {
            this.delegate.reset();
        }
    }

    /* JADX INFO: renamed from: t9.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010 J\u000f\u0010'\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010*R\u0018\u00100\u001a\u00060,j\u0002`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lt9/c$c;", "Lt9/c;", "Lr9/c;", "db", "", "sql", "<init>", "(Lr9/c;Ljava/lang/String;)V", "", "index", "", "value", "", "g", "(I[B)V", "", "i", "(ID)V", "", "f", "(IJ)V", "U0", "(ILjava/lang/String;)V", "h", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getLong", "(I)J", "R1", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "B0", "()Z", "reset", "()V", "close", "Lr9/g;", "Landroidx/sqlite/driver/SupportStatement;", "e", "Lr9/g;", "delegate", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class C0311c extends c {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private final g delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0311c(@NotNull r9.c cVar, @NotNull String str) {
            super(cVar, str, null);
            Intrinsics.checkNotNullParameter(cVar, "db");
            Intrinsics.checkNotNullParameter(str, "sql");
            this.delegate = cVar.C1(str);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public boolean B0() throws KotlinNothingValueException {
            u();
            this.delegate.execute();
            return false;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public String R1(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void U0(int index, @NotNull String value) throws KotlinNothingValueException {
            Intrinsics.checkNotNullParameter(value, "value");
            u();
            this.delegate.N(index, value);
        }

        @Override // q9.d, java.lang.AutoCloseable
        public void close() throws IOException {
            this.delegate.close();
            q(true);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void f(int index, long value) throws KotlinNothingValueException {
            u();
            this.delegate.f(index, value);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void g(int index, @NotNull byte[] value) throws KotlinNothingValueException {
            Intrinsics.checkNotNullParameter(value, "value");
            u();
            this.delegate.g(index, value);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public byte[] getBlob(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public int getColumnCount() throws KotlinNothingValueException {
            u();
            return 0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public String getColumnName(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public double getDouble(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public long getLong(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void h(int index) throws KotlinNothingValueException {
            u();
            this.delegate.h(index);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void i(int index, double value) throws KotlinNothingValueException {
            u();
            this.delegate.i(index, value);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public boolean isNull(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void reset() throws KotlinNothingValueException {
            u();
        }
    }

    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\n\b\u0002\u0018\u0000 I2\u00020\u0001:\u0001JB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010+J\u000f\u00102\u001a\u00020,H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u000fJ\u000f\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u0010\u000fJ\u000f\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010\u000fR\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010?R\u001e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010BR\u001e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lt9/c$d;", "Lt9/c;", "Lr9/c;", "db", "", "sql", "<init>", "(Lr9/c;Ljava/lang/String;)V", "", "columnType", "index", "", "Q", "(II)V", "V", "()V", "Landroid/database/Cursor;", "Y", "()Landroid/database/Cursor;", "c", "W", "(Landroid/database/Cursor;I)V", "", "value", "g", "(I[B)V", "", "i", "(ID)V", "", "f", "(IJ)V", "U0", "(ILjava/lang/String;)V", "h", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getLong", "(I)J", "R1", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "B0", "()Z", "reset", "P", "close", "", "e", "[I", "bindingTypes", "", "[J", "longBindings", "", "[D", "doubleBindings", "", "[Ljava/lang/String;", "stringBindings", "[[B", "blobBindings", "j", "Landroid/database/Cursor;", "cursor", "k", "a", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class d extends c {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private int[] bindingTypes;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        private long[] longBindings;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        private double[] doubleBindings;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        private String[] stringBindings;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        private byte[][] blobBindings;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        private Cursor cursor;

        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"t9/c$d$b", "Lr9/f;", "Lr9/e;", "statement", "", "c", "(Lr9/e;)V", "", "b", "()Ljava/lang/String;", "sql", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b implements f {
            b() {
            }

            @Override // r9.f
            /* JADX INFO: renamed from: b */
            public String getQuery() {
                return d.this.getSql();
            }

            @Override // r9.f
            public void c(r9.e statement) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                int length = d.this.bindingTypes.length;
                for (int i = 1; i < length; i++) {
                    int i2 = d.this.bindingTypes[i];
                    if (i2 == 1) {
                        statement.f(i, d.this.longBindings[i]);
                    } else if (i2 == 2) {
                        statement.i(i, d.this.doubleBindings[i]);
                    } else if (i2 == 3) {
                        String str = d.this.stringBindings[i];
                        Intrinsics.checkNotNull(str);
                        statement.N(i, str);
                    } else if (i2 == 4) {
                        byte[] bArr = d.this.blobBindings[i];
                        Intrinsics.checkNotNull(bArr);
                        statement.g(i, bArr);
                    } else if (i2 == 5) {
                        statement.h(i);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull r9.c cVar, @NotNull String str) {
            super(cVar, str, null);
            Intrinsics.checkNotNullParameter(cVar, "db");
            Intrinsics.checkNotNullParameter(str, "sql");
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        private final void Q(int columnType, int index) {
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

        private final void V() {
            if (this.cursor == null) {
                this.cursor = getDb().L1(new b());
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        private final void W(Cursor c, int index) throws KotlinNothingValueException {
            if (index < 0 || index >= c.getColumnCount()) {
                q9.a.b(25, "column index out of range");
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        private final Cursor Y() throws KotlinNothingValueException {
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor;
            }
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public boolean B0() throws KotlinNothingValueException {
            u();
            V();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public void P() throws KotlinNothingValueException {
            u();
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public String R1(int index) throws KotlinNothingValueException {
            u();
            Cursor cursorY = Y();
            W(cursorY, index);
            String string = cursorY.getString(index);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void U0(int index, @NotNull String value) throws KotlinNothingValueException {
            Intrinsics.checkNotNullParameter(value, "value");
            u();
            Q(3, index);
            this.bindingTypes[index] = 3;
            this.stringBindings[index] = value;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d, java.lang.AutoCloseable
        public void close() throws KotlinNothingValueException {
            if (!getIsClosed()) {
                P();
                reset();
            }
            q(true);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void f(int index, long value) throws KotlinNothingValueException {
            u();
            Q(1, index);
            this.bindingTypes[index] = 1;
            this.longBindings[index] = value;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void g(int index, @NotNull byte[] value) throws KotlinNothingValueException {
            Intrinsics.checkNotNullParameter(value, "value");
            u();
            Q(4, index);
            this.bindingTypes[index] = 4;
            this.blobBindings[index] = value;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public byte[] getBlob(int index) throws KotlinNothingValueException {
            u();
            Cursor cursorY = Y();
            W(cursorY, index);
            byte[] blob = cursorY.getBlob(index);
            Intrinsics.checkNotNullExpressionValue(blob, "getBlob(...)");
            return blob;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public int getColumnCount() throws KotlinNothingValueException {
            u();
            V();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public String getColumnName(int index) throws KotlinNothingValueException {
            u();
            V();
            Cursor cursor = this.cursor;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            W(cursor, index);
            String columnName = cursor.getColumnName(index);
            Intrinsics.checkNotNullExpressionValue(columnName, "getColumnName(...)");
            return columnName;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public double getDouble(int index) throws KotlinNothingValueException {
            u();
            Cursor cursorY = Y();
            W(cursorY, index);
            return cursorY.getDouble(index);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public long getLong(int index) throws KotlinNothingValueException {
            u();
            Cursor cursorY = Y();
            W(cursorY, index);
            return cursorY.getLong(index);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void h(int index) throws KotlinNothingValueException {
            u();
            Q(5, index);
            this.bindingTypes[index] = 5;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void i(int index, double value) throws KotlinNothingValueException {
            u();
            Q(2, index);
            this.bindingTypes[index] = 2;
            this.doubleBindings[index] = value;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public boolean isNull(int index) throws KotlinNothingValueException {
            u();
            Cursor cursorY = Y();
            W(cursorY, index);
            return cursorY.isNull(index);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void reset() throws KotlinNothingValueException {
            u();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                cursor.close();
            }
            this.cursor = null;
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\"J\u000f\u0010)\u001a\u00020#H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000eH\u0016¢\u0006\u0004\b-\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00062"}, d2 = {"Lt9/c$e;", "Lt9/c;", "Lr9/c;", "db", "", "sql", "Lt9/c$a$b;", "operation", "<init>", "(Lr9/c;Ljava/lang/String;Lt9/c$a$b;)V", "", "index", "", "value", "", "g", "(I[B)V", "", "i", "(ID)V", "", "f", "(IJ)V", "U0", "(ILjava/lang/String;)V", "h", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getLong", "(I)J", "R1", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "B0", "()Z", "reset", "()V", "close", "e", "Lt9/c$a$b;", "getOperation", "()Lt9/c$a$b;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class e extends c {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private final Companion.b operation;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Companion.b.values().length];
                try {
                    iArr[Companion.b.END.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Companion.b.ROLLBACK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Companion.b.BEGIN_EXCLUSIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Companion.b.BEGIN_IMMEDIATE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Companion.b.BEGIN_DEFERRED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull r9.c cVar, @NotNull String str, @NotNull Companion.b bVar) {
            super(cVar, str, null);
            Intrinsics.checkNotNullParameter(cVar, "db");
            Intrinsics.checkNotNullParameter(str, "sql");
            Intrinsics.checkNotNullParameter(bVar, "operation");
            this.operation = bVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // q9.d
        public boolean B0() throws NoWhenBranchMatchedException {
            int i = a.a[this.operation.ordinal()];
            if (i == 1) {
                getDb().Y0();
                getDb().g1();
                return false;
            }
            if (i == 2) {
                getDb().g1();
                return false;
            }
            if (i == 3) {
                getDb().beginTransaction();
                return false;
            }
            if (i == 4) {
                getDb().z();
                return false;
            }
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            getDb().T();
            return false;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public String R1(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void U0(int index, @NotNull String value) throws KotlinNothingValueException {
            Intrinsics.checkNotNullParameter(value, "value");
            u();
            q9.a.b(25, "column index out of range");
            throw new KotlinNothingValueException();
        }

        @Override // q9.d, java.lang.AutoCloseable
        public void close() {
            q(true);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void f(int index, long value) throws KotlinNothingValueException {
            u();
            q9.a.b(25, "column index out of range");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void g(int index, @NotNull byte[] value) throws KotlinNothingValueException {
            Intrinsics.checkNotNullParameter(value, "value");
            u();
            q9.a.b(25, "column index out of range");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public byte[] getBlob(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public int getColumnCount() throws KotlinNothingValueException {
            u();
            return 0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public String getColumnName(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public double getDouble(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public long getLong(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void h(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(25, "column index out of range");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void i(int index, double value) throws KotlinNothingValueException {
            u();
            q9.a.b(25, "column index out of range");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public boolean isNull(int index) throws KotlinNothingValueException {
            u();
            q9.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void reset() throws KotlinNothingValueException {
            u();
        }
    }

    public /* synthetic */ c(r9.c cVar, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, str);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    protected final r9.c getDb() {
        return this.db;
    }

    /* JADX INFO: renamed from: isClosed, reason: from getter */
    protected final boolean getIsClosed() {
        return this.isClosed;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    protected final String getSql() {
        return this.sql;
    }

    protected final void q(boolean z) {
        this.isClosed = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    protected final void u() throws KotlinNothingValueException {
        if (this.isClosed) {
            q9.a.b(21, "statement is closed");
            throw new KotlinNothingValueException();
        }
    }

    private c(r9.c cVar, String str) {
        this.db = cVar;
        this.sql = str;
    }
}
