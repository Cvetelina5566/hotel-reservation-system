@Entity
@Data
class RoomDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private String bedType;
    private boolean hasBalcony;
}