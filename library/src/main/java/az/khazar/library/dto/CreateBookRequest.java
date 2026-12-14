package az.khazar.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateBookRequest(
        @NotBlank(message = "Ad mütləqdir")
        @Size(max = 200, message = "Ad çox uzundur")
        String title,

        @NotBlank(message = "Müəllif mütləqdir")
        String author,

        @Pattern(regexp = "\\d{13}", message = "ISBN 13 rəqəmdən ibarət olmalıdır")
        String isbn,

        @Min(value = 1, message = "Kitabda ən azı 1 səhifə olmalıdır")
        int pages
) {
}