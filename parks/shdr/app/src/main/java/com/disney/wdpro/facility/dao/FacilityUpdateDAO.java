package com.disney.wdpro.facility.dao;

import android.database.sqlite.SQLiteDatabase;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.configuration.FacilityServicesConfiguration;
import com.disney.wdpro.database.DisneyCursor;
import com.disney.wdpro.database.DisneyDatabase;
import com.disney.wdpro.database.DisneySqlStatement;
import com.disney.wdpro.database.DisneySqliteOpenHelperWrapper;
import com.disney.wdpro.database.schema.Column;
import com.disney.wdpro.database.schema.TableDefinition;
import com.disney.wdpro.facility.business.ReportWriter;
import com.disney.wdpro.facility.dto.CouponDTO;
import com.disney.wdpro.facility.dto.DescriptionDTO;
import com.disney.wdpro.facility.dto.FacetDTO;
import com.disney.wdpro.facility.dto.FacetGroupDTO;
import com.disney.wdpro.facility.dto.FacilitiesIdDTO;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facility.dto.FacilityDTO;
import com.disney.wdpro.facility.dto.LocationDTO;
import com.disney.wdpro.facility.dto.MediaDTO;
import com.disney.wdpro.facility.dto.PolicyDTO;
import com.disney.wdpro.facility.dto.PriceDTO;
import com.disney.wdpro.facility.dto.ProductVersionDTO;
import com.disney.wdpro.facility.dto.RelatedMediasDTO;
import com.disney.wdpro.facility.dto.TicketsDTO;
import com.disney.wdpro.facility.model.ExtraInsModel;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.RelatedCoupons;
import com.disney.wdpro.facility.model.RelatedProducts;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facility.util.CoordinateUtil;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FacilityUpdateDAO {
    private static final String FACILITY_COUPON_EXIST_QUERY = "SELECT * FROM FacilityCoupons WHERE facilityId = ?";
    private static final String FACILITY_RELATED_MEDIAS_QUERY = "SELECT * FROM " + TableDefinition.Tables.RELATED_MEDIAS.name + " WHERE facilityId = ?";
    private static final String FACILITY_RESERVE_ENTRIES_QUERY = "SELECT * FROM " + TableDefinition.Tables.RESERVE_ENTRIES.name + " WHERE facilityId = ?";
    private static final String FACILITY_TICKET_EXIST_QUERY = "SELECT * FROM FacilityTickets WHERE facilityId = ?";
    private static final String FACILITY_TYPE_DPA_POINTS = "dpaPoint";
    private static final String FACILITY_TYPE_PARKPREMIERACCESS_POINTS = "parkPremierAccessPoint";
    private static final String FACILITY_TYPE_POINT_OF_INTEREST = "point-of-interest";
    private static final double PLUS_DIVIDER = 2.0d;
    private static final String SQL_DELETE_FACILITY_COUPONS = "facilityId = ?";
    private static final String SQL_DELETE_FACILITY_TICKETS = "facilityId = ?";
    private FacilityServicesConfiguration facilityServiceConfiguration;
    private DisneySqliteOpenHelperWrapper sqliteOpenHelper;
    private ReportWriter syncReportWriter;
    private final List<String> validTables = new ArrayList();

    private static class FacilitySyncInsertException extends Exception {
        private static final long serialVersionUID = 1;

        public FacilitySyncInsertException(String str, Throwable th) {
            super(str, th);
        }
    }

    @Inject
    public FacilityUpdateDAO(DisneySqliteOpenHelperWrapper disneySqliteOpenHelperWrapper, ReportWriter reportWriter, FacilityServicesConfiguration facilityServicesConfiguration) {
        this.sqliteOpenHelper = (DisneySqliteOpenHelperWrapper) Preconditions.checkNotNull(disneySqliteOpenHelperWrapper);
        this.syncReportWriter = reportWriter;
        this.facilityServiceConfiguration = (FacilityServicesConfiguration) Preconditions.checkNotNull(facilityServicesConfiguration);
    }

    private void addPrimaryLocationToSqlStatement(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO) {
        double latitude;
        double longitude;
        FacilityDTO.DataFacilityType type = facilityDTO.getType();
        FacilityDTO.DataFacilityType dataFacilityType = FacilityDTO.DataFacilityType.RESORT_AREA;
        double d = TangramUtils.DEFAULT_ZERO_MARGIN;
        if (type == dataFacilityType || type == FacilityDTO.DataFacilityType.ENTERTAINMENT_VENUE || type == FacilityDTO.DataFacilityType.WATER_PARK || type == FacilityDTO.DataFacilityType.THEME_PARK) {
            LocationDTO.Coordinate primaryLocation = facilityDTO.getPrimaryLocation(LocationDTO.CoordinateKey.GUEST_ENTRANCE);
            if (primaryLocation != null) {
                latitude = primaryLocation.getLatitude();
                longitude = primaryLocation.getLongitude();
            } else {
                LocationDTO.Coordinate primaryLocation2 = facilityDTO.getPrimaryLocation(LocationDTO.CoordinateKey.NORTH_EAST_BOUND);
                LocationDTO.Coordinate primaryLocation3 = facilityDTO.getPrimaryLocation(LocationDTO.CoordinateKey.SOUTH_WEST_BOUND);
                if (primaryLocation2 == null || primaryLocation3 == null) {
                    longitude = 0.0d;
                    latitude = 0.0d;
                } else {
                    latitude = (primaryLocation3.getLatitude() + primaryLocation2.getLatitude()) / PLUS_DIVIDER;
                    double longitude2 = primaryLocation2.getLongitude();
                    double longitude3 = primaryLocation3.getLongitude();
                    if (primaryLocation3.getLongitude() > longitude2 && longitude2 <= TangramUtils.DEFAULT_ZERO_MARGIN) {
                        longitude2 += 360.0d;
                    }
                    longitude = (longitude2 + longitude3) / PLUS_DIVIDER;
                }
            }
        } else {
            LocationDTO.Coordinate primaryLocation4 = facilityDTO.getPrimaryLocation(LocationDTO.CoordinateKey.GUEST_ENTRANCE);
            if (primaryLocation4 != null) {
                latitude = primaryLocation4.getLatitude();
                longitude = primaryLocation4.getLongitude();
            } else {
                facilityDTO.getId();
                ReportWriter reportWriter = this.syncReportWriter;
                if (reportWriter != null) {
                    reportWriter.writeLine("   insert WARNING facility is missing a GUEST_ENTRANCE");
                }
                longitude = 0.0d;
                latitude = 0.0d;
            }
        }
        if (latitude == TangramUtils.DEFAULT_ZERO_MARGIN || longitude == TangramUtils.DEFAULT_ZERO_MARGIN) {
            d = latitude;
        } else {
            double[] dArrConvertCoordinates = convertCoordinates(latitude, longitude);
            double d2 = dArrConvertCoordinates[0];
            double d3 = dArrConvertCoordinates[1];
            if (LatitudeLongitude.isLatitudeLongitudeValid(d2, d3)) {
                d = d2;
                longitude = d3;
            } else {
                longitude = 0.0d;
            }
        }
        TableDefinition.FacilityTable facilityTable = TableDefinition.Tables.FACILITIES;
        disneySqlStatement.bindDouble(facilityTable.COLUMN_PRIMARY_LOCATION_LAT, d);
        disneySqlStatement.bindDouble(facilityTable.COLUMN_PRIMARY_LOCATION_LNG, longitude);
    }

    private double[] convertCoordinates(double d, double d2) {
        return FacilityServicesConfiguration.CoordinateSystemType.BD == this.facilityServiceConfiguration.getCoordinateSystemType() ? CoordinateUtil.convertWGSToBD(d, d2) : new double[]{d, d2};
    }

    private void deleteAllVirtualLocationsForGuestService(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO) {
        if (facilityDTO == null || disneySqlStatement == null) {
            return;
        }
        String str = String.format(Locale.US, "%%:%s", facilityDTO.getId());
        disneySqlStatement.clearBindings();
        disneySqlStatement.bindString(1, str);
        disneySqlStatement.execute();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteAssembleProductionVersionForType(DisneyDatabase disneyDatabase, String str) {
        TableDefinition.ProductVersionTable productVersionTable = TableDefinition.Tables.ASSEMBLE_VERSIONS;
        if (isTableValid(disneyDatabase, productVersionTable.name)) {
            String str2 = String.format(productVersionTable.COLUMN_ASSEMBLE_TYPE.getColumnName() + " = '%s' ", str);
            String str3 = productVersionTable.name;
            String[] strArr = new String[0];
            if (disneyDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) disneyDatabase, str3, str2, strArr);
            } else {
                disneyDatabase.delete(str3, str2, strArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteCategories(DisneyDatabase disneyDatabase) {
        TableDefinition.CategoriesTable categoriesTable = TableDefinition.Tables.CATEGORIES;
        if (isTableValid(disneyDatabase, categoriesTable.name)) {
            String str = categoriesTable.name;
            String[] strArr = new String[0];
            if (disneyDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) disneyDatabase, str, null, strArr);
            } else {
                disneyDatabase.delete(str, null, strArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteCategoriesOrders(DisneyDatabase disneyDatabase) {
        TableDefinition.FacilitiesOrderTable facilitiesOrderTable = TableDefinition.Tables.FACILITIES_ORDER;
        if (isTableValid(disneyDatabase, facilitiesOrderTable.name)) {
            String str = facilitiesOrderTable.name;
            String[] strArr = new String[0];
            if (disneyDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) disneyDatabase, str, null, strArr);
            } else {
                disneyDatabase.delete(str, null, strArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteFacetGroupsForFacilityType(DisneyDatabase disneyDatabase, String str) {
        TableDefinition.FacetGroupsTable facetGroupsTable = TableDefinition.Tables.FACET_GROUPS;
        if (isTableValid(disneyDatabase, facetGroupsTable.name)) {
            String str2 = String.format(facetGroupsTable.COLUMN_FACILITY_TYPE.getColumnName() + " = '%s' ", str);
            String str3 = facetGroupsTable.name;
            String[] strArr = new String[0];
            if (disneyDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) disneyDatabase, str3, str2, strArr);
            } else {
                disneyDatabase.delete(str3, str2, strArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteFacilitiesForTable(DisneyDatabase disneyDatabase, String str, Column column, List<String> list) {
        if (isTableValid(disneyDatabase, str)) {
            StringBuilder sb = new StringBuilder();
            Joiner joinerSkipNulls = Joiner.on("\",\"").skipNulls();
            sb.append(column.getColumnName());
            sb.append(" IN (\"");
            sb.append(joinerSkipNulls.join(list));
            sb.append("\")");
            String string = sb.toString();
            String[] strArr = new String[0];
            if (disneyDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) disneyDatabase, str, string, strArr);
            } else {
                disneyDatabase.delete(str, string, strArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteTagGroupsForFacilityType(DisneyDatabase disneyDatabase, String str) {
        TableDefinition.TagGroupsTable tagGroupsTable = TableDefinition.Tables.TAG_GROUPS;
        if (isTableValid(disneyDatabase, tagGroupsTable.name)) {
            String str2 = String.format(tagGroupsTable.COLUMN_FACILITY_TYPE.getColumnName() + " = '%s' ", str);
            String str3 = tagGroupsTable.name;
            String[] strArr = new String[0];
            if (disneyDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) disneyDatabase, str3, str2, strArr);
            } else {
                disneyDatabase.delete(str3, str2, strArr);
            }
        }
    }

    private FacetDTO getFacetByGroup(FacilityDTO facilityDTO, String str) {
        List<FacetDTO> facets = facilityDTO.getFacets();
        if (facets != null) {
            for (FacetDTO facetDTO : facets) {
                if (str.equals(facetDTO.getGroup())) {
                    return facetDTO;
                }
            }
        }
        return new FacetDTO();
    }

    private void insertDPAPointsLocation(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO) {
        List<LocationDTO> locationByType = facilityDTO.getLocationByType(FACILITY_TYPE_DPA_POINTS);
        if (locationByType != null) {
            insertVirtualLocation(disneySqlStatement, facilityDTO, locationByType, FACILITY_TYPE_DPA_POINTS);
        }
    }

    private void insertDetailFacet(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, FacilityDTO facilityDTO) {
        disneySqlStatement2.clearBindings();
        disneySqlStatement2.bindString(1, facilityDTO.getId());
        disneySqlStatement2.execute();
        List<FacetDTO> detailFacets = facilityDTO.getDetailFacets();
        if (detailFacets != null) {
            for (FacetDTO facetDTO : detailFacets) {
                disneySqlStatement.clearBindings();
                TableDefinition.DetailFacetTable detailFacetTable = TableDefinition.Tables.DETAIL_FACETS;
                disneySqlStatement.bindString(detailFacetTable.COLUMN_FACILITY_ID, facilityDTO.getId());
                disneySqlStatement.bindString(detailFacetTable.COLUMN_FACET_ID, facetDTO.getFacetId());
                disneySqlStatement.bindString(detailFacetTable.COLUMN_FACET_URL_FRIENDLY_ID, facetDTO.getUrlFriendlyId());
                disneySqlStatement.bindString(detailFacetTable.COLUMN_FACET_VALUE, facetDTO.getName());
                disneySqlStatement.bindString(detailFacetTable.COLUMN_FACET_CATEGORY, facetDTO.getGroup());
                disneySqlStatement.bindStringOrNull(detailFacetTable.COLUMN_FACET_SUB_CATEGORY, facetDTO.getSubGroup());
                disneySqlStatement.execute();
            }
        }
    }

    private void insertFacilictyPolicies(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, List<PolicyDTO> list, FacilityDTO facilityDTO) {
        disneySqlStatement2.clearBindings();
        disneySqlStatement2.bindString(TableDefinition.Tables.FACILITY_POLICIES.COLUMN_FACILITY_ID, facilityDTO.getId());
        disneySqlStatement2.execute();
        for (PolicyDTO policyDTO : list) {
            disneySqlStatement.clearBindings();
            TableDefinition.FacilityPoliciesTable facilityPoliciesTable = TableDefinition.Tables.FACILITY_POLICIES;
            disneySqlStatement.bindString(facilityPoliciesTable.COLUMN_FACILITY_ID, facilityDTO.getId());
            disneySqlStatement.bindString(facilityPoliciesTable.COLUMN_POLICY_ID, policyDTO.getId());
            disneySqlStatement.bindString(facilityPoliciesTable.COLUMN_POLICY_NAME, policyDTO.getName());
            disneySqlStatement.bindString(facilityPoliciesTable.COLUMN_POLICY_GROUP, policyDTO.getGroup());
            disneySqlStatement.bindStringOrNull(facilityPoliciesTable.COLUMN_POLICY_DESCRIPTION_TYPE, policyDTO.getType());
            disneySqlStatement.bindStringOrNull(facilityPoliciesTable.COLUMN_POLICY_DESCRIPTION_TEXT, policyDTO.getText());
            disneySqlStatement.execute();
        }
    }

    private void insertFacility(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO) {
        disneySqlStatement.clearBindings();
        TableDefinition.FacilityTable facilityTable = TableDefinition.Tables.FACILITIES;
        disneySqlStatement.bindString(facilityTable.COLUMN_FACILITY_ID, facilityDTO.getId());
        disneySqlStatement.bindString(facilityTable.COLUMN_NAME, facilityDTO.getName());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_TYPE, facilityDTO.getType() == null ? null : facilityDTO.getType().getType());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_URL, facilityDTO.getWebLink());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_PHONE, facilityDTO.getPhone());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_SMALL_THUMB, facilityDTO.getImageUrl(MediaDTO.MediaType.SMALL_THUMB));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DETAIL_IMAGE, facilityDTO.getImageUrl(MediaDTO.MediaType.DETAIL_HERO));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DIGITAL_REDEMPTION_IMAGE, facilityDTO.getImageUrl(MediaDTO.MediaType.DIGITAL_REDEMPTION));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DESCRIPTION, facilityDTO.getDescription(DescriptionDTO.DescriptionType.SHORT_DESCRIPTION));
        Column column = facilityTable.COLUMN_ANCESTOR_DESTINATION_ID;
        FacilityDTO.DataFacilityType dataFacilityType = FacilityDTO.DataFacilityType.DESTINATION;
        disneySqlStatement.bindStringOrNull(column, facilityDTO.getAncestor(dataFacilityType));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_LAND, facilityDTO.getAncestor(FacilityDTO.DataFacilityType.LAND));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_THEME_PARK, facilityDTO.getAncestor(FacilityDTO.DataFacilityType.THEME_PARK));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_WATER_PARK, facilityDTO.getAncestor(FacilityDTO.DataFacilityType.WATER_PARK));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_RESORT, facilityDTO.getAncestor(FacilityDTO.DataFacilityType.RESORT));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_RESORT_AREA, facilityDTO.getAncestor(FacilityDTO.DataFacilityType.RESORT_AREA));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_ENTERTAINMENT_VENUE, facilityDTO.getAncestor(FacilityDTO.DataFacilityType.ENTERTAINMENT_VENUE));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_DESTINATION, facilityDTO.getAncestor(dataFacilityType));
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ALTERNATE_IDENTIFIER, facilityDTO.getCacheId());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_SPONSOR_NAME, facilityDTO.getSponsorName());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_SUB_TYPE, facilityDTO.getSubType());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_PRICE_RANGE, getFacetByGroup(facilityDTO, "priceRange").getName());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_RESORT_GROUPING, getFacetByGroup(facilityDTO, "resortActivityGrouping").getUrlFriendlyId());
        disneySqlStatement.bindLong(facilityTable.COLUMN_FAST_PASS, facilityDTO.hasFastPass() ? 1L : 0L);
        disneySqlStatement.bindLong(facilityTable.COLUMN_FAST_PASS_PLUS, facilityDTO.hasFastPassPlus() ? 1L : 0L);
        disneySqlStatement.bindLong(facilityTable.COLUMN_DISNEY_OWNED, facilityDTO.hasDisneyOwned() ? 1L : 0L);
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DURATION, facilityDTO.getDuration());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_START_DATE, facilityDTO.getStartDate());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_END_DATE, facilityDTO.getEndDate());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_MAP_ICON, facilityDTO.getMapIcon());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DISABLE_MAP_ICON, facilityDTO.getMapDisableIcon());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DISPLAY_IN, facilityDTO.getDisplayIn());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_FACILITY_CLOSE_ACTION, facilityDTO.getFacilityCloseAction());
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_FACILITY_FEATURED_DISHES_URL, facilityDTO.getFeaturedDishesUrl());
        disneySqlStatement.bindLong(facilityTable.COLUMN_HIDE_OPERATION_HOURS, facilityDTO.hasHideOperationHours() ? 1L : 0L);
        disneySqlStatement.bindLong(facilityTable.COLUMN_MULTI_LOCATION, facilityDTO.hasMultiLocation() ? 1L : 0L);
        disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_MULTI_LOCATION_LABEL, facilityDTO.getMultiLocationLabel());
        addPrimaryLocationToSqlStatement(disneySqlStatement, facilityDTO);
        disneySqlStatement.execute();
    }

    private void insertFacilityFacet(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, FacilityDTO facilityDTO) {
        disneySqlStatement2.clearBindings();
        disneySqlStatement2.bindString(1, facilityDTO.getId());
        disneySqlStatement2.execute();
        List<FacetDTO> facets = facilityDTO.getFacets();
        if (facets != null) {
            for (FacetDTO facetDTO : facets) {
                disneySqlStatement.clearBindings();
                TableDefinition.FacilityFacetTable facilityFacetTable = TableDefinition.Tables.FACILITY_FACETS;
                disneySqlStatement.bindString(facilityFacetTable.COLUMN_FACILITY_ID, facilityDTO.getId());
                disneySqlStatement.bindString(facilityFacetTable.COLUMN_FACET_ID, facetDTO.getFacetId());
                disneySqlStatement.bindString(facilityFacetTable.COLUMN_FACET_URL_FRIENDLY_ID, facetDTO.getUrlFriendlyId());
                disneySqlStatement.bindString(facilityFacetTable.COLUMN_FACET_VALUE, facetDTO.getName());
                disneySqlStatement.bindString(facilityFacetTable.COLUMN_FACET_CATEGORY, facetDTO.getGroup());
                disneySqlStatement.bindStringOrNull(facilityFacetTable.COLUMN_FACET_SUB_CATEGORY, facetDTO.getSubGroup());
                disneySqlStatement.execute();
            }
        }
    }

    private void insertListFacet(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, FacilityDTO facilityDTO) {
        disneySqlStatement2.clearBindings();
        disneySqlStatement2.bindString(1, facilityDTO.getId());
        disneySqlStatement2.execute();
        List<FacetDTO> listFacets = facilityDTO.getListFacets();
        if (listFacets != null) {
            for (FacetDTO facetDTO : listFacets) {
                disneySqlStatement.clearBindings();
                TableDefinition.ListFacetTable listFacetTable = TableDefinition.Tables.LIST_FACETS;
                disneySqlStatement.bindString(listFacetTable.COLUMN_FACILITY_ID, facilityDTO.getId());
                disneySqlStatement.bindString(listFacetTable.COLUMN_FACET_ID, facetDTO.getFacetId());
                disneySqlStatement.bindString(listFacetTable.COLUMN_FACET_URL_FRIENDLY_ID, facetDTO.getUrlFriendlyId());
                disneySqlStatement.bindString(listFacetTable.COLUMN_FACET_VALUE, facetDTO.getName());
                disneySqlStatement.bindString(listFacetTable.COLUMN_FACET_CATEGORY, facetDTO.getGroup());
                disneySqlStatement.bindStringOrNull(listFacetTable.COLUMN_FACET_SUB_CATEGORY, facetDTO.getSubGroup());
                disneySqlStatement.execute();
            }
        }
    }

    private void insertLocation(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, FacilityDTO facilityDTO) {
        FacilityDTO.DataFacilityType type = facilityDTO.getType();
        if (type == FacilityDTO.DataFacilityType.RESORT_AREA || type == FacilityDTO.DataFacilityType.ENTERTAINMENT_VENUE || type == FacilityDTO.DataFacilityType.WATER_PARK || type == FacilityDTO.DataFacilityType.THEME_PARK || type == FacilityDTO.DataFacilityType.DESTINATION) {
            disneySqlStatement2.clearBindings();
            disneySqlStatement2.bindString(1, facilityDTO.getId());
            disneySqlStatement2.execute();
            insertLocationHelper(disneySqlStatement, facilityDTO, LocationDTO.CoordinateKey.NORTH_EAST_BOUND);
            insertLocationHelper(disneySqlStatement, facilityDTO, LocationDTO.CoordinateKey.SOUTH_WEST_BOUND);
        }
    }

    private void insertLocationHelper(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO, LocationDTO.CoordinateKey coordinateKey) {
        disneySqlStatement.clearBindings();
        TableDefinition.LocationsTable locationsTable = TableDefinition.Tables.LOCATIONS;
        disneySqlStatement.bindString(locationsTable.COLUMN_FACILITY_ID, facilityDTO.getId());
        disneySqlStatement.bindString(locationsTable.COLUMN_NAME, coordinateKey.getName());
        LocationDTO.Coordinate primaryLocation = facilityDTO.getPrimaryLocation(coordinateKey);
        if (primaryLocation != null) {
            double[] dArrConvertCoordinates = convertCoordinates(primaryLocation.getLatitude(), primaryLocation.getLongitude());
            disneySqlStatement.bindDouble(locationsTable.COLUMN_LATITUDE, dArrConvertCoordinates[0]);
            disneySqlStatement.bindDouble(locationsTable.COLUMN_LONGITUDE, dArrConvertCoordinates[1]);
        }
        disneySqlStatement.execute();
    }

    private void insertParkPremierAccessPointsLocation(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO) {
        List<LocationDTO> locationByType = facilityDTO.getLocationByType(FACILITY_TYPE_PARKPREMIERACCESS_POINTS);
        if (locationByType != null) {
            insertVirtualLocation(disneySqlStatement, facilityDTO, locationByType, FACILITY_TYPE_PARKPREMIERACCESS_POINTS);
        }
    }

    private void insertPricesAsFacets(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO) {
        List<PriceDTO> prices = facilityDTO.getPrices();
        if (prices != null) {
            for (PriceDTO priceDTO : prices) {
                disneySqlStatement.clearBindings();
                TableDefinition.FacilityFacetTable facilityFacetTable = TableDefinition.Tables.FACILITY_FACETS;
                disneySqlStatement.bindString(facilityFacetTable.COLUMN_FACILITY_ID, facilityDTO.getId());
                disneySqlStatement.bindString(facilityFacetTable.COLUMN_FACET_ID, priceDTO.getType());
                disneySqlStatement.bindString(facilityFacetTable.COLUMN_FACET_VALUE, priceDTO.getCurrency() + " " + priceDTO.getAmount());
                disneySqlStatement.bindString(facilityFacetTable.COLUMN_FACET_CATEGORY, "priceAsFacet");
                disneySqlStatement.bindStringOrNull(facilityFacetTable.COLUMN_FACET_SUB_CATEGORY, priceDTO.getPriceDisclaimer());
                disneySqlStatement.execute();
            }
        }
    }

    private void insertPrimaryLocationsAsVirtualLocations(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO, boolean z) {
        List<LocationDTO> locationByType = facilityDTO.getLocationByType("primaryLocation");
        if (z || locationByType.size() > 1) {
            insertVirtualLocation(disneySqlStatement, facilityDTO, locationByType, FACILITY_TYPE_POINT_OF_INTEREST);
        }
    }

    private void insertRelatedCoupons(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, List<RelatedCoupons> list, String str) {
        if (list == null) {
            return;
        }
        if (disneySqlStatement2 != null) {
            disneySqlStatement2.clearBindings();
            disneySqlStatement2.bindString(TableDefinition.Tables.RELATEDCOUPONS.COLUMN_FACILITY_COUPONS_KEY, str);
            disneySqlStatement2.execute();
        }
        for (RelatedCoupons relatedCoupons : list) {
            disneySqlStatement.clearBindings();
            TableDefinition.FacilityCouponsTable facilityCouponsTable = TableDefinition.Tables.RELATEDCOUPONS;
            disneySqlStatement.bindString(facilityCouponsTable.COLUMN_FACILITY_COUPONS_KEY, str);
            disneySqlStatement.bindLong(facilityCouponsTable.COLUMN_FACILITY_COUPONS_ORDER, relatedCoupons.getDisplayOrder());
            disneySqlStatement.bindString(facilityCouponsTable.COLUMN_FACILITY_COUPONS_PRODUCT_TYPE_ID, relatedCoupons.getProductTypeId());
            disneySqlStatement.execute();
        }
    }

    private void insertRelatedMedias(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, FacilityDTO facilityDTO) {
        disneySqlStatement2.clearBindings();
        disneySqlStatement2.bindString(TableDefinition.Tables.RELATED_MEDIAS.COLUMN_MEDIAS_ID, facilityDTO.getId());
        disneySqlStatement2.execute();
        List<RelatedMediasDTO> relatedMedias = facilityDTO.getRelatedMedias();
        if (relatedMedias != null && relatedMedias.isEmpty()) {
            deleteFacilityRelatedMedias(facilityDTO);
            return;
        }
        if (relatedMedias != null) {
            for (RelatedMediasDTO relatedMediasDTO : relatedMedias) {
                if (relatedMediasDTO != null) {
                    disneySqlStatement.clearBindings();
                    TableDefinition.FacilityRelatedMediasTable facilityRelatedMediasTable = TableDefinition.Tables.RELATED_MEDIAS;
                    disneySqlStatement.bindString(facilityRelatedMediasTable.COLUMN_MEDIAS_ID, facilityDTO.getId());
                    String title = "";
                    disneySqlStatement.bindString(facilityRelatedMediasTable.COLUMN_MEDIAS_IMAGE_URL, relatedMediasDTO.getDisplay() != null ? relatedMediasDTO.getDisplay().getUrl() : "");
                    disneySqlStatement.bindString(facilityRelatedMediasTable.COLUMN_MEDIAS_THUMBNAIL_URL, relatedMediasDTO.getThumbnail() != null ? relatedMediasDTO.getThumbnail().getUrl() : "");
                    disneySqlStatement.bindString(facilityRelatedMediasTable.COLUMN_MEDIAS_VIDEO_URL, (relatedMediasDTO.getSources() == null || relatedMediasDTO.getSources().isEmpty()) ? "" : relatedMediasDTO.getSources().get(0));
                    disneySqlStatement.bindString(facilityRelatedMediasTable.COLUMN_MEDIAS_TYPE, relatedMediasDTO.getType());
                    Column column = facilityRelatedMediasTable.COLUMN_MEDIAS_TITLE;
                    if (relatedMediasDTO.getDisplay() != null) {
                        if (!"".equals(relatedMediasDTO.getDisplay().getTitle())) {
                            title = relatedMediasDTO.getDisplay().getTitle();
                        } else if (relatedMediasDTO.getThumbnail() != null) {
                            title = relatedMediasDTO.getThumbnail().getTitle();
                        }
                    }
                    disneySqlStatement.bindString(column, title);
                    disneySqlStatement.execute();
                }
            }
        }
    }

    private void insertRelatedProducts(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, RelatedProducts relatedProducts, String str) {
        if (disneySqlStatement2 != null) {
            disneySqlStatement2.clearBindings();
            disneySqlStatement2.bindString(TableDefinition.Tables.RELATEDPRODUCTS.COLUMN_FACILITY_RELATED_KEY, str);
            disneySqlStatement2.execute();
        }
        if (relatedProducts.getHotFood() != null && relatedProducts.getHotFood().size() > 0) {
            for (String str2 : relatedProducts.getHotFood()) {
                disneySqlStatement.clearBindings();
                TableDefinition.FacilityRelatedProductsTable facilityRelatedProductsTable = TableDefinition.Tables.RELATEDPRODUCTS;
                disneySqlStatement.bindString(facilityRelatedProductsTable.COLUMN_FACILITY_RELATED_KEY, str);
                disneySqlStatement.bindString(facilityRelatedProductsTable.COLUMN_FACILITY_RELATED_FOOD_IDS, str2);
                disneySqlStatement.execute();
            }
        }
        if (relatedProducts.getAttraction() != null && relatedProducts.getAttraction().size() > 0) {
            for (String str3 : relatedProducts.getAttraction()) {
                disneySqlStatement.clearBindings();
                TableDefinition.FacilityRelatedProductsTable facilityRelatedProductsTable2 = TableDefinition.Tables.RELATEDPRODUCTS;
                disneySqlStatement.bindString(facilityRelatedProductsTable2.COLUMN_FACILITY_RELATED_KEY, str);
                disneySqlStatement.bindString(facilityRelatedProductsTable2.COLUMN_FACILITY_RELATED_ATTRACTION_IDS, str3);
                disneySqlStatement.execute();
            }
        }
        if (relatedProducts.getRestaurant() != null && relatedProducts.getRestaurant().size() > 0) {
            for (String str4 : relatedProducts.getRestaurant()) {
                disneySqlStatement.clearBindings();
                TableDefinition.FacilityRelatedProductsTable facilityRelatedProductsTable3 = TableDefinition.Tables.RELATEDPRODUCTS;
                disneySqlStatement.bindString(facilityRelatedProductsTable3.COLUMN_FACILITY_RELATED_KEY, str);
                disneySqlStatement.bindString(facilityRelatedProductsTable3.COLUMN_FACILITY_RELATED_RESTAURANT_IDS, str4);
                disneySqlStatement.execute();
            }
        }
        if (relatedProducts.getEntertainment() != null && relatedProducts.getEntertainment().size() > 0) {
            for (String str5 : relatedProducts.getEntertainment()) {
                disneySqlStatement.clearBindings();
                TableDefinition.FacilityRelatedProductsTable facilityRelatedProductsTable4 = TableDefinition.Tables.RELATEDPRODUCTS;
                disneySqlStatement.bindString(facilityRelatedProductsTable4.COLUMN_FACILITY_RELATED_KEY, str);
                disneySqlStatement.bindString(facilityRelatedProductsTable4.COLUMN_FACILITY_RELATED_ENTERTAINMENT_IDS, str5);
                disneySqlStatement.execute();
            }
        }
        if (relatedProducts.getFindInHere() == null || relatedProducts.getFindInHere().size() <= 0) {
            return;
        }
        for (String str6 : relatedProducts.getFindInHere()) {
            disneySqlStatement.clearBindings();
            TableDefinition.FacilityRelatedProductsTable facilityRelatedProductsTable5 = TableDefinition.Tables.RELATEDPRODUCTS;
            disneySqlStatement.bindString(facilityRelatedProductsTable5.COLUMN_FACILITY_RELATED_KEY, str);
            disneySqlStatement.bindString(facilityRelatedProductsTable5.COLUMN_FACILITY_RELATED_FIND_IDS, str6);
            disneySqlStatement.execute();
        }
    }

    private void insertRelatedTickets(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, List<RelatedTickets> list, String str) {
        if (disneySqlStatement2 != null) {
            disneySqlStatement2.clearBindings();
            disneySqlStatement2.bindString(TableDefinition.Tables.RELATEDTICKETS.COLUMN_FACILITY_TICKETS_KEY, str);
            disneySqlStatement2.execute();
        }
        for (RelatedTickets relatedTickets : list) {
            disneySqlStatement.clearBindings();
            TableDefinition.FacilityTicketsTable facilityTicketsTable = TableDefinition.Tables.RELATEDTICKETS;
            disneySqlStatement.bindString(facilityTicketsTable.COLUMN_FACILITY_TICKETS_KEY, str);
            disneySqlStatement.bindString(facilityTicketsTable.COLUMN_FACILITY_TICKETS_CATEGORY_ID, relatedTickets.getCategoryId());
            disneySqlStatement.bindString(facilityTicketsTable.COLUMN_FACILITY_TICKETS_PRODUCT_TYPE_ID, relatedTickets.getProductTypeId());
            disneySqlStatement.execute();
        }
    }

    private void insertReserveEntries(DisneySqlStatement disneySqlStatement, DisneySqlStatement disneySqlStatement2, FacilityDTO facilityDTO) {
        disneySqlStatement2.clearBindings();
        disneySqlStatement2.bindString(TableDefinition.Tables.RESERVE_ENTRIES.COLUMN_FACILITY_ID, facilityDTO.getId());
        disneySqlStatement2.execute();
        List<ExtraInsModel.ReserveEntriesBean> reserveEntries = facilityDTO.getReserveEntries();
        if (reserveEntries != null && reserveEntries.isEmpty()) {
            deleteFacilityReserveEntries(facilityDTO);
            return;
        }
        if (reserveEntries != null) {
            for (ExtraInsModel.ReserveEntriesBean reserveEntriesBean : reserveEntries) {
                if (reserveEntriesBean != null) {
                    disneySqlStatement.clearBindings();
                    TableDefinition.FacilityReserveEntriesTable facilityReserveEntriesTable = TableDefinition.Tables.RESERVE_ENTRIES;
                    disneySqlStatement.bindString(facilityReserveEntriesTable.COLUMN_FACILITY_ID, facilityDTO.getId());
                    disneySqlStatement.bindString(facilityReserveEntriesTable.COLUMN_ACTIVE_TOGGLE, String.valueOf(reserveEntriesBean.isActiveToggle()));
                    disneySqlStatement.bindString(facilityReserveEntriesTable.COLUMN_TITLE_ZH, reserveEntriesBean.getTitleZh());
                    disneySqlStatement.bindString(facilityReserveEntriesTable.COLUMN_TITLE_EN, reserveEntriesBean.getTitleEn());
                    disneySqlStatement.bindString(facilityReserveEntriesTable.COLUMN_ICON_URL, reserveEntriesBean.getReserveIconUrl());
                    disneySqlStatement.bindString(facilityReserveEntriesTable.COLUMN_ROUT_PATH, reserveEntriesBean.getRoutPath());
                    disneySqlStatement.execute();
                }
            }
        }
    }

    private void insertVantageAndPrimaryLocations(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(facilityDTO.getLocationByType("vantagePoint"));
        arrayList.addAll(facilityDTO.getLocationByType("primaryLocation"));
        if (arrayList.size() > 1) {
            insertVirtualLocation(disneySqlStatement, facilityDTO, arrayList, FACILITY_TYPE_POINT_OF_INTEREST);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00fe  */
    private void insertVirtualLocation(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO, List<LocationDTO> list, String str) {
        double d;
        if (disneySqlStatement == null || facilityDTO == null) {
            return;
        }
        for (LocationDTO locationDTO : list) {
            disneySqlStatement.clearBindings();
            String str2 = String.format(Locale.US, "%s:%s", locationDTO.getId(), facilityDTO.getId());
            TableDefinition.FacilityTable facilityTable = TableDefinition.Tables.FACILITIES;
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_FACILITY_ID, str2);
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_NAME, locationDTO.getName());
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_TYPE, str);
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_SMALL_THUMB, facilityDTO.getImageUrl(MediaDTO.MediaType.SMALL_THUMB));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DETAIL_IMAGE, facilityDTO.getImageUrl(MediaDTO.MediaType.DETAIL_HERO));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DIGITAL_REDEMPTION_IMAGE, facilityDTO.getImageUrl(MediaDTO.MediaType.DIGITAL_REDEMPTION));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DESCRIPTION, facilityDTO.getDescription(DescriptionDTO.DescriptionType.SHORT_DESCRIPTION));
            Column column = facilityTable.COLUMN_ANCESTOR_DESTINATION_ID;
            FacilityDTO.DataFacilityType dataFacilityType = FacilityDTO.DataFacilityType.DESTINATION;
            disneySqlStatement.bindStringOrNull(column, facilityDTO.getAncestor(dataFacilityType));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_SUB_TYPE, facilityDTO.getSubType());
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_PHONE, facilityDTO.getPhone());
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_URL, facilityDTO.getWebLink());
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_MAP_ICON, facilityDTO.getMapIcon());
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_DISABLE_MAP_ICON, facilityDTO.getMapDisableIcon());
            if (locationDTO.getFinderPoiHero() != null) {
                disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_POI_IMAGE_URL, locationDTO.getFinderPoiHero().getUrl());
            } else {
                disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_POI_IMAGE_URL, "");
            }
            if (locationDTO.getFinderPoiSquare() != null) {
                disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_POI_SQUARE_IMAGE_URL, locationDTO.getFinderPoiSquare().getUrl());
            } else {
                disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_POI_SQUARE_IMAGE_URL, "");
            }
            LocationDTO.Coordinate coordinateForKey = locationDTO.getCoordinateForKey(LocationDTO.CoordinateKey.GUEST_ENTRANCE);
            double d2 = TangramUtils.DEFAULT_ZERO_MARGIN;
            if (coordinateForKey != null) {
                double[] dArrConvertCoordinates = convertCoordinates(coordinateForKey.getLatitude(), coordinateForKey.getLongitude());
                double d3 = dArrConvertCoordinates[0];
                d = dArrConvertCoordinates[1];
                if (LatitudeLongitude.isLatitudeLongitudeValid(d3, d)) {
                    d2 = d3;
                } else {
                    d = 0.0d;
                }
            } else {
                d = 0.0d;
            }
            disneySqlStatement.bindDouble(facilityTable.COLUMN_PRIMARY_LOCATION_LAT, d2);
            disneySqlStatement.bindDouble(facilityTable.COLUMN_PRIMARY_LOCATION_LNG, d);
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_LAND, locationDTO.getAncestor(FacilityDTO.DataFacilityType.LAND));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_THEME_PARK, locationDTO.getAncestor(FacilityDTO.DataFacilityType.THEME_PARK));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_WATER_PARK, locationDTO.getAncestor(FacilityDTO.DataFacilityType.WATER_PARK));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_RESORT, locationDTO.getAncestor(FacilityDTO.DataFacilityType.RESORT));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_RESORT_AREA, locationDTO.getAncestor(FacilityDTO.DataFacilityType.RESORT_AREA));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_ENTERTAINMENT_VENUE, locationDTO.getAncestor(FacilityDTO.DataFacilityType.ENTERTAINMENT_VENUE));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_DESTINATION, locationDTO.getAncestor(dataFacilityType));
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_FACILITY, facilityDTO.getId());
            disneySqlStatement.bindStringOrNull(facilityTable.COLUMN_ANCESTOR_FACILITY_TYPE, facilityDTO.getType().getType());
            disneySqlStatement.execute();
        }
    }

    private void insertVirtualLocationForEntertainment(DisneySqlStatement disneySqlStatement, FacilityDTO facilityDTO) {
        insertVirtualLocation(disneySqlStatement, facilityDTO, facilityDTO.getLocationByType("vantagePoint"), FACILITY_TYPE_POINT_OF_INTEREST);
    }

    private boolean isTableValid(DisneyDatabase disneyDatabase, String str) {
        DisneyCursor disneyCursorRawQuery = null;
        boolean z = false;
        try {
            if (this.validTables.contains(str)) {
                z = true;
            } else if (disneyDatabase != null) {
                disneyCursorRawQuery = disneyDatabase.rawQuery("select DISTINCT tbl_name from sqlite_master where tbl_name = '" + str + "'", null);
                if (disneyCursorRawQuery != null && disneyCursorRawQuery.getCount() > 0) {
                    this.validTables.add(str);
                    z = true;
                }
            }
            return z;
        } catch (Exception unused) {
            return false;
        } finally {
            if (disneyCursorRawQuery != null) {
                disneyCursorRawQuery.close();
            }
        }
    }

    public void deleteFacilities(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
            TableDefinition.FacilityTable facilityTable = TableDefinition.Tables.FACILITIES;
            deleteFacilitiesForTable(writableDatabase, facilityTable.name, facilityTable.COLUMN_FACILITY_ID, list);
            deleteFacilitiesForTable(writableDatabase, facilityTable.name, facilityTable.COLUMN_ANCESTOR_FACILITY, list);
        } catch (RuntimeException e) {
            new RuntimeException(String.format("Failed to Delete facilities %s: ", Joiner.on(", ").join(list)), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void deleteFacilityCoupons(String str) {
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        if (writableDatabase.rawQuery(FACILITY_COUPON_EXIST_QUERY, str).getCount() > 0) {
            String str2 = TableDefinition.Tables.RELATEDCOUPONS.name;
            String[] strArr = {str};
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str2, "facilityId = ?", strArr);
            } else {
                writableDatabase.delete(str2, "facilityId = ?", strArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void deleteFacilityRelatedMedias(FacilityDTO facilityDTO) {
        if (facilityDTO == null) {
            return;
        }
        String[] strArr = {facilityDTO.getId()};
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        if (writableDatabase.rawQuery(FACILITY_RELATED_MEDIAS_QUERY, strArr).getCount() > 0) {
            String str = TableDefinition.Tables.RELATED_MEDIAS.name;
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str, "facilityId = ?", strArr);
            } else {
                writableDatabase.delete(str, "facilityId = ?", strArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void deleteFacilityReserveEntries(FacilityDTO facilityDTO) {
        if (facilityDTO == null) {
            return;
        }
        String[] strArr = {facilityDTO.getId()};
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        if (writableDatabase.rawQuery(FACILITY_RESERVE_ENTRIES_QUERY, strArr).getCount() > 0) {
            String str = TableDefinition.Tables.RESERVE_ENTRIES.name;
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str, "facilityId = ?", strArr);
            } else {
                writableDatabase.delete(str, "facilityId = ?", strArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void deleteFacilityTickets(String str) {
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        if (writableDatabase.rawQuery(FACILITY_TICKET_EXIST_QUERY, str).getCount() > 0) {
            String str2 = TableDefinition.Tables.RELATEDTICKETS.name;
            String[] strArr = {str};
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str2, "facilityId = ?", strArr);
            } else {
                writableDatabase.delete(str2, "facilityId = ?", strArr);
            }
        }
    }

    public DisneyCursor getAllFacilitiesCacheId(String str) {
        String str2 = TableDefinition.Tables.FACILITIES.COLUMN_ANCESTOR_FACILITY.getQualifiedColumnName() + " IS NULL";
        return this.sqliteOpenHelper.getReadableDatabase().rawQuery("select alternate_identifier from Facilities where " + str2, new String[0]);
    }

    public DisneyCursor getRelatedMedias() {
        TableDefinition.Tables.RELATED_MEDIAS.COLUMN_MEDIAS_TYPE.getQualifiedColumnName();
        return this.sqliteOpenHelper.getReadableDatabase().rawQuery("select type from FacilityRelatedMedias", new String[0]);
    }

    public void insertAssembleFacilitiesOrder(List<FacilityCategoryDTO> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        DisneySqlStatement disneySqlStatementCompileStatement = writableDatabase.compileStatement(TableDefinition.Tables.FACILITIES_ORDER.getInsertStatement());
        deleteCategoriesOrders(writableDatabase);
        for (FacilityCategoryDTO facilityCategoryDTO : list) {
            if (facilityCategoryDTO.getFacilitiesIds() != null && facilityCategoryDTO.getFacilitiesIds().size() != 0) {
                for (FacilitiesIdDTO facilitiesIdDTO : facilityCategoryDTO.getFacilitiesIds()) {
                    if (facilitiesIdDTO != null) {
                        disneySqlStatementCompileStatement.clearBindings();
                        TableDefinition.FacilitiesOrderTable facilitiesOrderTable = TableDefinition.Tables.FACILITIES_ORDER;
                        disneySqlStatementCompileStatement.bindString(facilitiesOrderTable.COLUMN_FACILITIES_ORDER_ID, facilitiesIdDTO.getId() != null ? facilitiesIdDTO.getId() : "");
                        disneySqlStatementCompileStatement.bindLong(facilitiesOrderTable.COLUMN_FACILITIES_ORDER_SORT, (String.valueOf(facilitiesIdDTO.getOrder()) == null || "".equals(String.valueOf(facilitiesIdDTO.getOrder()))) ? 0L : facilitiesIdDTO.getOrder());
                        disneySqlStatementCompileStatement.bindString(facilitiesOrderTable.COLUMN_FACILITIES_ORDER_KEY, facilityCategoryDTO.getKey() != null ? facilityCategoryDTO.getKey() : "");
                        disneySqlStatementCompileStatement.execute();
                    }
                }
            }
        }
    }

    public void insertAssembleFacilityCategories(List<FacilityCategoryDTO> list) {
        if (list.size() == 0) {
            return;
        }
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        DisneySqlStatement disneySqlStatementCompileStatement = writableDatabase.compileStatement(TableDefinition.Tables.CATEGORIES.getInsertStatement());
        deleteCategories(writableDatabase);
        for (FacilityCategoryDTO facilityCategoryDTO : list) {
            if (facilityCategoryDTO != null) {
                disneySqlStatementCompileStatement.clearBindings();
                TableDefinition.CategoriesTable categoriesTable = TableDefinition.Tables.CATEGORIES;
                disneySqlStatementCompileStatement.bindString(categoriesTable.COLUMN_CATEGORY_KEY, facilityCategoryDTO.getKey() != null ? facilityCategoryDTO.getKey() : "");
                disneySqlStatementCompileStatement.bindString(categoriesTable.COLUMN_CATEGORY_NAME, facilityCategoryDTO.getName() != null ? facilityCategoryDTO.getName() : "");
                disneySqlStatementCompileStatement.bindString(categoriesTable.COLUMN_CATEGORY_ICON, facilityCategoryDTO.getIcon() != null ? facilityCategoryDTO.getIcon() : "");
                disneySqlStatementCompileStatement.bindString(categoriesTable.COLUMN_CATEGORY_IMAGE, facilityCategoryDTO.getImage() != null ? facilityCategoryDTO.getImage() : "");
                disneySqlStatementCompileStatement.bindString(categoriesTable.COLUMN_CATEGORY_DISABLE_IMAGE, facilityCategoryDTO.getDisabledImage() != null ? facilityCategoryDTO.getDisabledImage() : "");
                disneySqlStatementCompileStatement.bindString(categoriesTable.COLUMN_CATEGORY_MAP_UNSELECT_IMAGE, facilityCategoryDTO.getMapUnselectImage() != null ? facilityCategoryDTO.getMapUnselectImage() : "");
                disneySqlStatementCompileStatement.bindString(categoriesTable.COLUMN_CATEGORY_MAP_SELECTED_IMAGE, facilityCategoryDTO.getMapSelectedImage() != null ? facilityCategoryDTO.getMapSelectedImage() : "");
                disneySqlStatementCompileStatement.bindLong(categoriesTable.COLUMN_CATEGORY_ENABLE, facilityCategoryDTO.getEnable() ? 1L : 0L);
                disneySqlStatementCompileStatement.bindLong(categoriesTable.COLUMN_CATEGORY_SORT, (String.valueOf(facilityCategoryDTO.getOrder()) == null || "".equals(String.valueOf(facilityCategoryDTO.getOrder()))) ? 0L : facilityCategoryDTO.getOrder());
                disneySqlStatementCompileStatement.bindLong(categoriesTable.COLUMN_CATEGORY_DISPLAY_FINDER, (facilityCategoryDTO.getDisplayIn() == null || facilityCategoryDTO.getDisplayIn().contains("MAP_LIST_PAGE")) ? 1L : 0L);
                disneySqlStatementCompileStatement.bindLong(categoriesTable.COLUMN_CATEGORY_DISPLAY_HOMEPAGE, (facilityCategoryDTO.getDisplayIn() == null || !facilityCategoryDTO.getDisplayIn().contains("HOT_PAGE")) ? 0L : 1L);
                disneySqlStatementCompileStatement.execute();
            }
        }
    }

    public void insertAssembleProductionVersion(ProductVersionDTO productVersionDTO) {
        if (productVersionDTO == null) {
            return;
        }
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        deleteAssembleProductionVersionForType(writableDatabase, productVersionDTO.getType());
        TableDefinition.ProductVersionTable productVersionTable = TableDefinition.Tables.ASSEMBLE_VERSIONS;
        DisneySqlStatement disneySqlStatementCompileStatement = writableDatabase.compileStatement(productVersionTable.getInsertStatement());
        disneySqlStatementCompileStatement.clearBindings();
        disneySqlStatementCompileStatement.bindString(productVersionTable.COLUMN_ASSEMBLE_TYPE, productVersionDTO.getType());
        disneySqlStatementCompileStatement.bindString(productVersionTable.COLUMN_ASSEMBLE_CLIENT_ID, productVersionDTO.getClientVersionId());
        disneySqlStatementCompileStatement.bindString(productVersionTable.COLUMN_ASSEMBLE_CURRENT_ID, productVersionDTO.getCurrentVersionId());
        disneySqlStatementCompileStatement.execute();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ee A[Catch: all -> 0x0118, TRY_LEAVE, TryCatch #8 {all -> 0x0118, blocks: (B:9:0x0102, B:11:0x0108, B:14:0x0111, B:98:0x02c8, B:100:0x02ee, B:26:0x0148, B:28:0x0164, B:29:0x0167, B:31:0x0170, B:33:0x0176, B:34:0x0179, B:37:0x0185, B:42:0x01aa, B:45:0x01b2, B:47:0x01be, B:49:0x01c7, B:51:0x01d9, B:58:0x01ff, B:60:0x0205, B:62:0x0215, B:75:0x025f, B:78:0x026b, B:83:0x027b, B:86:0x0284, B:88:0x028b), top: B:108:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0265  */
    /* JADX WARN: Code duplicated, block: B:82:0x0275  */
    /* JADX WARN: Code duplicated, block: B:85:0x0282  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a4  */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x02ee, please report this as an issue */
    public void insertFacilities(List<FacilityDTO> list) {
        DisneySqlStatement disneySqlStatement;
        DisneySqlStatement disneySqlStatement2;
        DisneySqlStatement disneySqlStatement3;
        DisneySqlStatement disneySqlStatement4;
        DisneySqlStatement disneySqlStatement5;
        ReportWriter reportWriter;
        DisneySqlStatement disneySqlStatement6;
        DisneySqlStatement disneySqlStatement7;
        ReportWriter reportWriter2;
        DisneySqlStatement disneySqlStatement8;
        DisneySqlStatement disneySqlStatement9;
        DisneySqlStatement disneySqlStatement10;
        if (list == null) {
            return;
        }
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        TableDefinition.FacilityTable facilityTable = TableDefinition.Tables.FACILITIES;
        DisneySqlStatement disneySqlStatementCompileStatement = writableDatabase.compileStatement(facilityTable.getInsertStatement());
        TableDefinition.LocationsTable locationsTable = TableDefinition.Tables.LOCATIONS;
        DisneySqlStatement disneySqlStatementCompileStatement2 = writableDatabase.compileStatement(locationsTable.getInsertStatement());
        TableDefinition.FacilityFacetTable facilityFacetTable = TableDefinition.Tables.FACILITY_FACETS;
        DisneySqlStatement disneySqlStatementCompileStatement3 = writableDatabase.compileStatement(facilityFacetTable.getInsertStatement());
        TableDefinition.ListFacetTable listFacetTable = TableDefinition.Tables.LIST_FACETS;
        DisneySqlStatement disneySqlStatementCompileStatement4 = writableDatabase.compileStatement(listFacetTable.getInsertStatement());
        TableDefinition.DetailFacetTable detailFacetTable = TableDefinition.Tables.DETAIL_FACETS;
        DisneySqlStatement disneySqlStatementCompileStatement5 = writableDatabase.compileStatement(detailFacetTable.getInsertStatement());
        DisneySqlStatement disneySqlStatementCompileStatement6 = writableDatabase.compileStatement(locationsTable.getDeleteStatementByFacilityId());
        DisneySqlStatement disneySqlStatementCompileStatement7 = writableDatabase.compileStatement(facilityFacetTable.getDeleteStatementByFacilityId());
        DisneySqlStatement disneySqlStatementCompileStatement8 = writableDatabase.compileStatement(listFacetTable.getDeleteStatementByFacilityId());
        DisneySqlStatement disneySqlStatementCompileStatement9 = writableDatabase.compileStatement(detailFacetTable.getDeleteStatementByFacilityId());
        DisneySqlStatement disneySqlStatementCompileStatement10 = writableDatabase.compileStatement(facilityTable.getVirtualFacilityDeleteStatementById());
        TableDefinition.FacilityPoliciesTable facilityPoliciesTable = TableDefinition.Tables.FACILITY_POLICIES;
        DisneySqlStatement disneySqlStatementCompileStatement11 = writableDatabase.compileStatement(facilityPoliciesTable.getInsertStatement());
        DisneySqlStatement disneySqlStatementCompileStatement12 = writableDatabase.compileStatement(facilityPoliciesTable.getDeleteStatementByFacilityId());
        TableDefinition.FacilityRelatedMediasTable facilityRelatedMediasTable = TableDefinition.Tables.RELATED_MEDIAS;
        DisneySqlStatement disneySqlStatementCompileStatement13 = writableDatabase.compileStatement(facilityRelatedMediasTable.getInsertStatement());
        DisneySqlStatement disneySqlStatementCompileStatement14 = writableDatabase.compileStatement(facilityRelatedMediasTable.getDeleteFacilityRelatedProductsTabStatement());
        TableDefinition.FacilityCouponsTable facilityCouponsTable = TableDefinition.Tables.RELATEDCOUPONS;
        DisneySqlStatement disneySqlStatement11 = disneySqlStatementCompileStatement14;
        DisneySqlStatement disneySqlStatementCompileStatement15 = writableDatabase.compileStatement(facilityCouponsTable.getInsertStatement());
        DisneySqlStatement disneySqlStatementCompileStatement16 = writableDatabase.compileStatement(facilityCouponsTable.getDeleteFacilityCouponsTabStatement());
        TableDefinition.FacilityTicketsTable facilityTicketsTable = TableDefinition.Tables.RELATEDTICKETS;
        DisneySqlStatement disneySqlStatement12 = disneySqlStatementCompileStatement16;
        DisneySqlStatement disneySqlStatementCompileStatement17 = writableDatabase.compileStatement(facilityTicketsTable.getInsertStatement());
        DisneySqlStatement disneySqlStatementCompileStatement18 = writableDatabase.compileStatement(facilityTicketsTable.getDeleteFacilityTicketsTabStatement());
        TableDefinition.FacilityRelatedProductsTable facilityRelatedProductsTable = TableDefinition.Tables.RELATEDPRODUCTS;
        DisneySqlStatement disneySqlStatement13 = disneySqlStatementCompileStatement18;
        DisneySqlStatement disneySqlStatementCompileStatement19 = writableDatabase.compileStatement(facilityRelatedProductsTable.getInsertStatement());
        DisneySqlStatement disneySqlStatementCompileStatement20 = writableDatabase.compileStatement(facilityRelatedProductsTable.getDeleteFacilityRelatedProductsTabStatement());
        TableDefinition.FacilityReserveEntriesTable facilityReserveEntriesTable = TableDefinition.Tables.RESERVE_ENTRIES;
        DisneySqlStatement disneySqlStatement14 = disneySqlStatementCompileStatement20;
        DisneySqlStatement disneySqlStatementCompileStatement21 = writableDatabase.compileStatement(facilityReserveEntriesTable.getInsertStatement());
        DisneySqlStatement disneySqlStatementCompileStatement22 = writableDatabase.compileStatement(facilityReserveEntriesTable.getDeleteFacilityReserveEntriesTabStatement());
        for (FacilityDTO facilityDTO : list) {
            writableDatabase = writableDatabase;
            writableDatabase.beginTransaction();
            try {
                try {
                    FacilityDTO.DataFacilityType type = facilityDTO.getType();
                    if (type == null) {
                        try {
                            facilityDTO.getId();
                            ReportWriter reportWriter3 = this.syncReportWriter;
                            if (reportWriter3 != null) {
                                disneySqlStatement10 = disneySqlStatementCompileStatement22;
                                try {
                                    reportWriter3.writeLine("   insert ERROR missing facility TYPE");
                                } catch (RuntimeException e) {
                                    e = e;
                                    disneySqlStatement = disneySqlStatementCompileStatement19;
                                    disneySqlStatement2 = disneySqlStatement10;
                                    disneySqlStatement5 = disneySqlStatementCompileStatement;
                                    facilityDTO.getId();
                                    e.getMessage();
                                    disneySqlStatement4 = disneySqlStatement2;
                                    disneySqlStatement3 = disneySqlStatement13;
                                    new FacilitySyncInsertException(String.format("Failed to Sync %s (%s): ", facilityDTO.getId(), facilityDTO.getName()), e);
                                    reportWriter = this.syncReportWriter;
                                    if (reportWriter != null) {
                                        reportWriter.writeLine("   insert ERROR exception:" + e.getMessage());
                                    }
                                    writableDatabase.endTransaction();
                                    disneySqlStatementCompileStatement = disneySqlStatement5;
                                    disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                                    disneySqlStatementCompileStatement19 = disneySqlStatement;
                                    disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                    disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                                    disneySqlStatement14 = disneySqlStatement14;
                                    disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                    disneySqlStatementCompileStatement22 = disneySqlStatement4;
                                    disneySqlStatement12 = disneySqlStatement12;
                                    disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                    disneySqlStatement13 = disneySqlStatement3;
                                }
                            } else {
                                disneySqlStatement10 = disneySqlStatementCompileStatement22;
                            }
                            writableDatabase.endTransaction();
                            disneySqlStatementCompileStatement22 = disneySqlStatement10;
                        } catch (RuntimeException e2) {
                            e = e2;
                            disneySqlStatement10 = disneySqlStatementCompileStatement22;
                        }
                    } else {
                        DisneySqlStatement disneySqlStatement15 = disneySqlStatementCompileStatement22;
                        insertFacility(disneySqlStatementCompileStatement, facilityDTO);
                        insertLocation(disneySqlStatementCompileStatement2, disneySqlStatementCompileStatement6, facilityDTO);
                        insertDPAPointsLocation(disneySqlStatementCompileStatement, facilityDTO);
                        insertParkPremierAccessPointsLocation(disneySqlStatementCompileStatement, facilityDTO);
                        insertFacilityFacet(disneySqlStatementCompileStatement3, disneySqlStatementCompileStatement7, facilityDTO);
                        insertListFacet(disneySqlStatementCompileStatement4, disneySqlStatementCompileStatement8, facilityDTO);
                        insertDetailFacet(disneySqlStatementCompileStatement5, disneySqlStatementCompileStatement9, facilityDTO);
                        insertPricesAsFacets(disneySqlStatementCompileStatement3, facilityDTO);
                        if (type == FacilityDTO.DataFacilityType.GUEST_SERVICE) {
                            deleteAllVirtualLocationsForGuestService(disneySqlStatementCompileStatement10, facilityDTO);
                        }
                        insertVantageAndPrimaryLocations(disneySqlStatementCompileStatement, facilityDTO);
                        List<PolicyDTO> policies = facilityDTO.getPolicies();
                        if (policies != null && !policies.isEmpty()) {
                            insertFacilictyPolicies(disneySqlStatementCompileStatement11, disneySqlStatementCompileStatement12, policies, facilityDTO);
                        }
                        if (facilityDTO.getRelatedMedias() != null) {
                            disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                            disneySqlStatement5 = disneySqlStatementCompileStatement;
                            disneySqlStatement6 = disneySqlStatement11;
                            try {
                                insertRelatedMedias(disneySqlStatementCompileStatement13, disneySqlStatement6, facilityDTO);
                            } catch (RuntimeException e3) {
                                e = e3;
                                DisneySqlStatement disneySqlStatement16 = disneySqlStatementCompileStatement19;
                                disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                                disneySqlStatement13 = disneySqlStatement13;
                                disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                disneySqlStatement12 = disneySqlStatement12;
                                disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                disneySqlStatement14 = disneySqlStatement14;
                                disneySqlStatement = disneySqlStatement16;
                                disneySqlStatement11 = disneySqlStatement6;
                                disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                disneySqlStatement2 = disneySqlStatement15;
                                facilityDTO.getId();
                                e.getMessage();
                                disneySqlStatement4 = disneySqlStatement2;
                                disneySqlStatement3 = disneySqlStatement13;
                                new FacilitySyncInsertException(String.format("Failed to Sync %s (%s): ", facilityDTO.getId(), facilityDTO.getName()), e);
                                reportWriter = this.syncReportWriter;
                                if (reportWriter != null) {
                                    reportWriter.writeLine("   insert ERROR exception:" + e.getMessage());
                                }
                                writableDatabase.endTransaction();
                                disneySqlStatementCompileStatement = disneySqlStatement5;
                                disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                                disneySqlStatementCompileStatement19 = disneySqlStatement;
                                disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                                disneySqlStatement14 = disneySqlStatement14;
                                disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                disneySqlStatementCompileStatement22 = disneySqlStatement4;
                                disneySqlStatement12 = disneySqlStatement12;
                                disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                disneySqlStatement13 = disneySqlStatement3;
                            }
                        } else {
                            disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                            disneySqlStatement5 = disneySqlStatementCompileStatement;
                            disneySqlStatement6 = disneySqlStatement11;
                        }
                        RelatedProducts relatedProducts = facilityDTO.getRelatedProducts();
                        if (relatedProducts != null) {
                            disneySqlStatement11 = disneySqlStatement6;
                            try {
                                disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                DisneySqlStatement disneySqlStatement17 = disneySqlStatementCompileStatement19;
                                disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                                DisneySqlStatement disneySqlStatement18 = disneySqlStatement14;
                                try {
                                    insertRelatedProducts(disneySqlStatement17, disneySqlStatement18, relatedProducts, facilityDTO.getId());
                                    if (relatedProducts.getCoupons() != null) {
                                        try {
                                            disneySqlStatement = disneySqlStatement17;
                                            disneySqlStatement8 = disneySqlStatementCompileStatement15;
                                            disneySqlStatement14 = disneySqlStatement18;
                                            disneySqlStatement9 = disneySqlStatement12;
                                            try {
                                                insertRelatedCoupons(disneySqlStatement8, disneySqlStatement9, relatedProducts.getCoupons(), facilityDTO.getId());
                                            } catch (RuntimeException e4) {
                                                e = e4;
                                                DisneySqlStatement disneySqlStatement19 = disneySqlStatementCompileStatement17;
                                                disneySqlStatement12 = disneySqlStatement9;
                                                disneySqlStatement13 = disneySqlStatement13;
                                                disneySqlStatementCompileStatement17 = disneySqlStatement19;
                                                disneySqlStatementCompileStatement15 = disneySqlStatement8;
                                                disneySqlStatement2 = disneySqlStatement15;
                                                facilityDTO.getId();
                                                e.getMessage();
                                                disneySqlStatement4 = disneySqlStatement2;
                                                disneySqlStatement3 = disneySqlStatement13;
                                                new FacilitySyncInsertException(String.format("Failed to Sync %s (%s): ", facilityDTO.getId(), facilityDTO.getName()), e);
                                                reportWriter = this.syncReportWriter;
                                                if (reportWriter != null) {
                                                    reportWriter.writeLine("   insert ERROR exception:" + e.getMessage());
                                                }
                                                writableDatabase.endTransaction();
                                                disneySqlStatementCompileStatement = disneySqlStatement5;
                                                disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                                                disneySqlStatementCompileStatement19 = disneySqlStatement;
                                                disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                                disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                                                disneySqlStatement14 = disneySqlStatement14;
                                                disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                                disneySqlStatementCompileStatement22 = disneySqlStatement4;
                                                disneySqlStatement12 = disneySqlStatement12;
                                                disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                                disneySqlStatement13 = disneySqlStatement3;
                                            }
                                        } catch (RuntimeException e5) {
                                            e = e5;
                                            disneySqlStatement = disneySqlStatement17;
                                            disneySqlStatement8 = disneySqlStatementCompileStatement15;
                                            disneySqlStatement14 = disneySqlStatement18;
                                            disneySqlStatement9 = disneySqlStatement12;
                                        }
                                    } else {
                                        disneySqlStatement = disneySqlStatement17;
                                        disneySqlStatement8 = disneySqlStatementCompileStatement15;
                                        disneySqlStatement14 = disneySqlStatement18;
                                        disneySqlStatement9 = disneySqlStatement12;
                                    }
                                    try {
                                        if (relatedProducts.getTickets() != null) {
                                            disneySqlStatementCompileStatement15 = disneySqlStatement8;
                                            disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                            disneySqlStatement12 = disneySqlStatement9;
                                            disneySqlStatement13 = disneySqlStatement13;
                                            try {
                                                insertRelatedTickets(disneySqlStatementCompileStatement17, disneySqlStatement13, relatedProducts.getTickets(), facilityDTO.getId());
                                            } catch (RuntimeException e6) {
                                                e = e6;
                                                disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                                disneySqlStatement2 = disneySqlStatement15;
                                                facilityDTO.getId();
                                                e.getMessage();
                                                disneySqlStatement4 = disneySqlStatement2;
                                                disneySqlStatement3 = disneySqlStatement13;
                                                new FacilitySyncInsertException(String.format("Failed to Sync %s (%s): ", facilityDTO.getId(), facilityDTO.getName()), e);
                                                reportWriter = this.syncReportWriter;
                                                if (reportWriter != null) {
                                                    reportWriter.writeLine("   insert ERROR exception:" + e.getMessage());
                                                }
                                                writableDatabase.endTransaction();
                                                disneySqlStatementCompileStatement = disneySqlStatement5;
                                                disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                                                disneySqlStatementCompileStatement19 = disneySqlStatement;
                                                disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                                disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                                                disneySqlStatement14 = disneySqlStatement14;
                                                disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                                disneySqlStatementCompileStatement22 = disneySqlStatement4;
                                                disneySqlStatement12 = disneySqlStatement12;
                                                disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                                disneySqlStatement13 = disneySqlStatement3;
                                            }
                                        } else {
                                            disneySqlStatementCompileStatement15 = disneySqlStatement8;
                                            disneySqlStatement12 = disneySqlStatement9;
                                        }
                                        if (facilityDTO.getReserveEntries() != null) {
                                            disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                            disneySqlStatement7 = disneySqlStatementCompileStatement21;
                                            disneySqlStatement2 = disneySqlStatement15;
                                            try {
                                                insertReserveEntries(disneySqlStatement7, disneySqlStatement2, facilityDTO);
                                            } catch (RuntimeException e7) {
                                                e = e7;
                                                facilityDTO = facilityDTO;
                                                disneySqlStatementCompileStatement21 = disneySqlStatement7;
                                                facilityDTO.getId();
                                                e.getMessage();
                                                disneySqlStatement4 = disneySqlStatement2;
                                                disneySqlStatement3 = disneySqlStatement13;
                                                new FacilitySyncInsertException(String.format("Failed to Sync %s (%s): ", facilityDTO.getId(), facilityDTO.getName()), e);
                                                reportWriter = this.syncReportWriter;
                                                if (reportWriter != null) {
                                                    reportWriter.writeLine("   insert ERROR exception:" + e.getMessage());
                                                }
                                                writableDatabase.endTransaction();
                                                disneySqlStatementCompileStatement = disneySqlStatement5;
                                                disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                                                disneySqlStatementCompileStatement19 = disneySqlStatement;
                                                disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                                disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                                                disneySqlStatement14 = disneySqlStatement14;
                                                disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                                disneySqlStatementCompileStatement22 = disneySqlStatement4;
                                                disneySqlStatement12 = disneySqlStatement12;
                                                disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                                disneySqlStatement13 = disneySqlStatement3;
                                            }
                                        } else {
                                            disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                            disneySqlStatement7 = disneySqlStatementCompileStatement21;
                                            disneySqlStatement2 = disneySqlStatement15;
                                        }
                                        writableDatabase.setTransactionSuccessful();
                                        reportWriter2 = this.syncReportWriter;
                                        if (reportWriter2 != null) {
                                            facilityDTO = facilityDTO;
                                            try {
                                                StringBuilder sb = new StringBuilder();
                                                disneySqlStatementCompileStatement21 = disneySqlStatement7;
                                                try {
                                                    sb.append("   inserted:");
                                                    sb.append(facilityDTO.getName());
                                                    reportWriter2.writeLine(sb.toString());
                                                } catch (RuntimeException e8) {
                                                    e = e8;
                                                    facilityDTO.getId();
                                                    e.getMessage();
                                                    disneySqlStatement4 = disneySqlStatement2;
                                                    disneySqlStatement3 = disneySqlStatement13;
                                                    new FacilitySyncInsertException(String.format("Failed to Sync %s (%s): ", facilityDTO.getId(), facilityDTO.getName()), e);
                                                    reportWriter = this.syncReportWriter;
                                                    if (reportWriter != null) {
                                                        reportWriter.writeLine("   insert ERROR exception:" + e.getMessage());
                                                    }
                                                    writableDatabase.endTransaction();
                                                }
                                            } catch (RuntimeException e9) {
                                                e = e9;
                                                disneySqlStatementCompileStatement21 = disneySqlStatement7;
                                                facilityDTO.getId();
                                                e.getMessage();
                                                disneySqlStatement4 = disneySqlStatement2;
                                                disneySqlStatement3 = disneySqlStatement13;
                                                new FacilitySyncInsertException(String.format("Failed to Sync %s (%s): ", facilityDTO.getId(), facilityDTO.getName()), e);
                                                reportWriter = this.syncReportWriter;
                                                if (reportWriter != null) {
                                                    reportWriter.writeLine("   insert ERROR exception:" + e.getMessage());
                                                }
                                                writableDatabase.endTransaction();
                                                disneySqlStatementCompileStatement = disneySqlStatement5;
                                                disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                                                disneySqlStatementCompileStatement19 = disneySqlStatement;
                                                disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                                disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                                                disneySqlStatement14 = disneySqlStatement14;
                                                disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                                disneySqlStatementCompileStatement22 = disneySqlStatement4;
                                                disneySqlStatement12 = disneySqlStatement12;
                                                disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                                disneySqlStatement13 = disneySqlStatement3;
                                            }
                                        } else {
                                            disneySqlStatementCompileStatement21 = disneySqlStatement7;
                                        }
                                        writableDatabase.endTransaction();
                                        disneySqlStatement4 = disneySqlStatement2;
                                        disneySqlStatement3 = disneySqlStatement13;
                                    } catch (RuntimeException e10) {
                                        e = e10;
                                        disneySqlStatementCompileStatement15 = disneySqlStatement8;
                                        disneySqlStatement12 = disneySqlStatement9;
                                        disneySqlStatement13 = disneySqlStatement13;
                                        disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                        disneySqlStatement2 = disneySqlStatement15;
                                        facilityDTO.getId();
                                        e.getMessage();
                                        disneySqlStatement4 = disneySqlStatement2;
                                        disneySqlStatement3 = disneySqlStatement13;
                                        new FacilitySyncInsertException(String.format("Failed to Sync %s (%s): ", facilityDTO.getId(), facilityDTO.getName()), e);
                                        reportWriter = this.syncReportWriter;
                                        if (reportWriter != null) {
                                            reportWriter.writeLine("   insert ERROR exception:" + e.getMessage());
                                        }
                                        writableDatabase.endTransaction();
                                        disneySqlStatementCompileStatement = disneySqlStatement5;
                                        disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                                        disneySqlStatementCompileStatement19 = disneySqlStatement;
                                        disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                        disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                                        disneySqlStatement14 = disneySqlStatement14;
                                        disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                        disneySqlStatementCompileStatement22 = disneySqlStatement4;
                                        disneySqlStatement12 = disneySqlStatement12;
                                        disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                                        disneySqlStatement13 = disneySqlStatement3;
                                    }
                                } catch (RuntimeException e11) {
                                    e = e11;
                                    disneySqlStatement = disneySqlStatement17;
                                    disneySqlStatement12 = disneySqlStatement12;
                                    disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                    disneySqlStatement14 = disneySqlStatement18;
                                }
                            } catch (RuntimeException e12) {
                                e = e12;
                                disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                                disneySqlStatement12 = disneySqlStatement12;
                                disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                                disneySqlStatement14 = disneySqlStatement14;
                                disneySqlStatement = disneySqlStatementCompileStatement19;
                                disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                            }
                            disneySqlStatementCompileStatement = disneySqlStatement5;
                            disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                            disneySqlStatementCompileStatement19 = disneySqlStatement;
                            disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                            disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                            disneySqlStatement14 = disneySqlStatement14;
                            disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                            disneySqlStatementCompileStatement22 = disneySqlStatement4;
                            disneySqlStatement12 = disneySqlStatement12;
                            disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                            disneySqlStatement13 = disneySqlStatement3;
                        } else {
                            disneySqlStatement11 = disneySqlStatement6;
                            disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                            disneySqlStatement12 = disneySqlStatement12;
                            disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                            disneySqlStatement14 = disneySqlStatement14;
                            disneySqlStatement = disneySqlStatementCompileStatement19;
                            disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                        }
                        disneySqlStatement13 = disneySqlStatement13;
                        if (facilityDTO.getReserveEntries() != null) {
                            disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                            disneySqlStatement7 = disneySqlStatementCompileStatement21;
                            disneySqlStatement2 = disneySqlStatement15;
                            insertReserveEntries(disneySqlStatement7, disneySqlStatement2, facilityDTO);
                        } else {
                            disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                            disneySqlStatement7 = disneySqlStatementCompileStatement21;
                            disneySqlStatement2 = disneySqlStatement15;
                        }
                        writableDatabase.setTransactionSuccessful();
                        reportWriter2 = this.syncReportWriter;
                        if (reportWriter2 != null) {
                            facilityDTO = facilityDTO;
                            StringBuilder sb2 = new StringBuilder();
                            disneySqlStatementCompileStatement21 = disneySqlStatement7;
                            sb2.append("   inserted:");
                            sb2.append(facilityDTO.getName());
                            reportWriter2.writeLine(sb2.toString());
                        } else {
                            disneySqlStatementCompileStatement21 = disneySqlStatement7;
                        }
                        writableDatabase.endTransaction();
                        disneySqlStatement4 = disneySqlStatement2;
                        disneySqlStatement3 = disneySqlStatement13;
                        disneySqlStatementCompileStatement = disneySqlStatement5;
                        disneySqlStatementCompileStatement2 = disneySqlStatementCompileStatement2;
                        disneySqlStatementCompileStatement19 = disneySqlStatement;
                        disneySqlStatementCompileStatement6 = disneySqlStatementCompileStatement6;
                        disneySqlStatementCompileStatement13 = disneySqlStatementCompileStatement13;
                        disneySqlStatement14 = disneySqlStatement14;
                        disneySqlStatementCompileStatement15 = disneySqlStatementCompileStatement15;
                        disneySqlStatementCompileStatement22 = disneySqlStatement4;
                        disneySqlStatement12 = disneySqlStatement12;
                        disneySqlStatementCompileStatement17 = disneySqlStatementCompileStatement17;
                        disneySqlStatement13 = disneySqlStatement3;
                    }
                } catch (RuntimeException e13) {
                    e = e13;
                    disneySqlStatement = disneySqlStatementCompileStatement19;
                    disneySqlStatement2 = disneySqlStatementCompileStatement22;
                }
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        }
    }

    public void insertOrUpdateFacetGroupsForFacilityType(List<FacetGroupDTO> list, String str) {
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        DisneySqlStatement disneySqlStatementCompileStatement = writableDatabase.compileStatement(TableDefinition.Tables.FACET_GROUPS.getInsertStatement());
        deleteFacetGroupsForFacilityType(writableDatabase, str);
        for (FacetGroupDTO facetGroupDTO : list) {
            for (FacetDTO facetDTO : facetGroupDTO.getFacets()) {
                disneySqlStatementCompileStatement.clearBindings();
                TableDefinition.FacetGroupsTable facetGroupsTable = TableDefinition.Tables.FACET_GROUPS;
                disneySqlStatementCompileStatement.bindString(facetGroupsTable.COLUMN_FACILITY_TYPE, str);
                disneySqlStatementCompileStatement.bindString(facetGroupsTable.COLUMN_FACET_CATEGORY, facetGroupDTO.getFacetGroupKey());
                disneySqlStatementCompileStatement.bindString(facetGroupsTable.COLUMN_FACET_CATEGORY_LEGEND, facetGroupDTO.getLegend());
                disneySqlStatementCompileStatement.bindString(facetGroupsTable.COLUMN_FACET_URL_FRIENDLY_ID, facetDTO.getUrlFriendlyId());
                disneySqlStatementCompileStatement.bindString(facetGroupsTable.COLUMN_FACET_VALUE, facetDTO.getName());
                disneySqlStatementCompileStatement.bindStringOrNull(facetGroupsTable.COLUMN_FACET_GROUPING, facetGroupDTO.getGrouping());
                disneySqlStatementCompileStatement.execute();
            }
        }
    }

    public void insertOrUpdateTagGroupsForFacilityType(List<FacetGroupDTO> list, String str) {
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        DisneySqlStatement disneySqlStatementCompileStatement = writableDatabase.compileStatement(TableDefinition.Tables.TAG_GROUPS.getInsertStatement());
        deleteTagGroupsForFacilityType(writableDatabase, str);
        for (FacetGroupDTO facetGroupDTO : list) {
            for (FacetDTO facetDTO : facetGroupDTO.getFacets()) {
                disneySqlStatementCompileStatement.clearBindings();
                TableDefinition.TagGroupsTable tagGroupsTable = TableDefinition.Tables.TAG_GROUPS;
                disneySqlStatementCompileStatement.bindString(tagGroupsTable.COLUMN_FACILITY_TYPE, str);
                disneySqlStatementCompileStatement.bindString(tagGroupsTable.COLUMN_FACET_CATEGORY, facetGroupDTO.getFacetGroupKey());
                disneySqlStatementCompileStatement.bindString(tagGroupsTable.COLUMN_FACET_CATEGORY_LEGEND, facetGroupDTO.getLegend());
                disneySqlStatementCompileStatement.bindString(tagGroupsTable.COLUMN_FACET_URL_FRIENDLY_ID, facetDTO.getUrlFriendlyId());
                disneySqlStatementCompileStatement.bindString(tagGroupsTable.COLUMN_FACET_VALUE, facetDTO.getName());
                disneySqlStatementCompileStatement.bindStringOrNull(tagGroupsTable.COLUMN_FACET_GROUPING, facetGroupDTO.getGrouping());
                disneySqlStatementCompileStatement.execute();
            }
        }
    }

    public void insertRelatedCoupons(List<RelatedCoupons> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        insertRelatedCoupons(this.sqliteOpenHelper.getWritableDatabase().compileStatement(TableDefinition.Tables.RELATEDCOUPONS.getInsertStatement()), null, list, str);
    }

    public void insertRelatedProducts(RelatedProducts relatedProducts, String str) {
        if (relatedProducts == null) {
            return;
        }
        DisneySqlStatement disneySqlStatementCompileStatement = this.sqliteOpenHelper.getWritableDatabase().compileStatement(TableDefinition.Tables.RELATEDPRODUCTS.getInsertStatement());
        disneySqlStatementCompileStatement.clearBindings();
        insertRelatedProducts(disneySqlStatementCompileStatement, null, relatedProducts, str);
    }

    public void insertRelatedTickets(List<RelatedTickets> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        insertRelatedTickets(this.sqliteOpenHelper.getWritableDatabase().compileStatement(TableDefinition.Tables.RELATEDTICKETS.getInsertStatement()), null, list, str);
    }

    public void reOrderFacets() {
        this.sqliteOpenHelper.getWritableDatabase().compileStatement(TableDefinition.Tables.FACILITY_FACETS.getUpdateOrderStatement()).execute();
    }

    public void updateFacilityDistances(List<Facility> list) {
        if (list == null) {
            return;
        }
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        for (Facility facility : list) {
            writableDatabase.execSQL("update Facilities set distance = ? where id = ?", new String[]{facility.getDistance(), facility.getId()});
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateRelatedCoupons(List<CouponDTO> list, String str) {
        if (list == null || list.size() == 0) {
            return;
        }
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        TableDefinition.FacilityCouponsTable facilityCouponsTable = TableDefinition.Tables.RELATEDCOUPONS;
        DisneySqlStatement disneySqlStatementCompileStatement = writableDatabase.compileStatement(facilityCouponsTable.getInsertStatement());
        if (writableDatabase.rawQuery(FACILITY_COUPON_EXIST_QUERY, str).getCount() > 0) {
            String str2 = facilityCouponsTable.name;
            String[] strArr = {str};
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str2, "facilityId = ?", strArr);
            } else {
                writableDatabase.delete(str2, "facilityId = ?", strArr);
            }
        }
        for (CouponDTO couponDTO : list) {
            if (couponDTO != null) {
                disneySqlStatementCompileStatement.clearBindings();
                TableDefinition.FacilityCouponsTable facilityCouponsTable2 = TableDefinition.Tables.RELATEDCOUPONS;
                disneySqlStatementCompileStatement.bindString(facilityCouponsTable2.COLUMN_FACILITY_COUPONS_KEY, str);
                disneySqlStatementCompileStatement.bindLong(facilityCouponsTable2.COLUMN_FACILITY_COUPONS_ORDER, couponDTO.getDisplayOrder());
                disneySqlStatementCompileStatement.bindString(facilityCouponsTable2.COLUMN_FACILITY_COUPONS_PRODUCT_TYPE_ID, couponDTO.getProductTypeId());
                disneySqlStatementCompileStatement.execute();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateRelatedTickets(List<TicketsDTO> list, String str) {
        if (list == null || list.size() == 0) {
            return;
        }
        DisneyDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
        TableDefinition.FacilityTicketsTable facilityTicketsTable = TableDefinition.Tables.RELATEDTICKETS;
        DisneySqlStatement disneySqlStatementCompileStatement = writableDatabase.compileStatement(facilityTicketsTable.getInsertStatement());
        if (writableDatabase.rawQuery(FACILITY_TICKET_EXIST_QUERY, str).getCount() > 0) {
            String str2 = facilityTicketsTable.name;
            String[] strArr = {str};
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.delete((SQLiteDatabase) writableDatabase, str2, "facilityId = ?", strArr);
            } else {
                writableDatabase.delete(str2, "facilityId = ?", strArr);
            }
        }
        for (TicketsDTO ticketsDTO : list) {
            if (ticketsDTO != null) {
                disneySqlStatementCompileStatement.clearBindings();
                TableDefinition.FacilityTicketsTable facilityTicketsTable2 = TableDefinition.Tables.RELATEDTICKETS;
                disneySqlStatementCompileStatement.bindString(facilityTicketsTable2.COLUMN_FACILITY_TICKETS_KEY, str);
                disneySqlStatementCompileStatement.bindString(facilityTicketsTable2.COLUMN_FACILITY_TICKETS_CATEGORY_ID, ticketsDTO.getCategoryId());
                disneySqlStatementCompileStatement.bindString(facilityTicketsTable2.COLUMN_FACILITY_TICKETS_PRODUCT_TYPE_ID, ticketsDTO.getProductTypeId());
                disneySqlStatementCompileStatement.execute();
            }
        }
    }
}
