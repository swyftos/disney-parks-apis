SELECT
	A.*,
	b.id IS NOT NULL as isAddedToPlan,
	c.id IS NOT NULL as isAddedToFavorites
FROM resort_activity as A
LEFT JOIN plan as B
    ON A.id = B.activityId
LEFT JOIN favorite_activity as C
    ON A.originalActivityId = C.id
