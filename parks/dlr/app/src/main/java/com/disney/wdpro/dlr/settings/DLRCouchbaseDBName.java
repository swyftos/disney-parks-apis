package com.disney.wdpro.dlr.settings;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dlr/settings/DLRCouchbaseDBName;", "", "<init>", "()V", "FINDER", "", "FINDER_TEST", "FINDER_SEMI_PRIVATE", "FINDER_PRIVATE", "DASHBOARD", "DASHBOARD_TEST", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DLRCouchbaseDBName {

    @NotNull
    public static final String DASHBOARD = "dashboard8.26.1";

    @NotNull
    public static final String DASHBOARD_TEST = "dashboardtest";

    @NotNull
    public static final String FINDER = "finder.82610";

    @NotNull
    public static final String FINDER_PRIVATE = "finder-private.82610";

    @NotNull
    public static final String FINDER_SEMI_PRIVATE = "finder-semi-private.82610";

    @NotNull
    public static final String FINDER_TEST = "findertest";

    @NotNull
    public static final DLRCouchbaseDBName INSTANCE = new DLRCouchbaseDBName();

    private DLRCouchbaseDBName() {
    }
}
