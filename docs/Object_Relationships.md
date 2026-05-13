# Relationships Summary

| Class       | Relationship | Target Class            |
| ----------- | ------------ | ----------------------- |
| Rider       | Association  | Ride                    |
| Driver      | Association  | Ride                    |
| Ride        | Composition  | FareReceipt             |
| RideService | Uses         | RideMatchingStrategy    |
| RideService | Uses         | FareCalculationStrategy |

---